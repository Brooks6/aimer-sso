/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/4/3 14:48
 */
package com.aimer.boot.service.impl;

import com.aimer.boot.service.TestService;
import org.geotools.data.simple.SimpleFeatureCollection;
import org.geotools.data.simple.SimpleFeatureIterator;
import org.geotools.kml.KMLConfiguration;
import org.geotools.xsd.Parser;
import org.opengis.feature.simple.SimpleFeature;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.FileInputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

@Service
public class TestServiceImpl implements TestService {

    @Override
    public String parseMapInfo(String path) {
        return parseKML(path);
    }

    @Override
    public String parseKML(String path) {
        try {
            // 创建 KML 解析器
            Parser parser = new Parser(new KMLConfiguration());

            // 解析 KML 文件
            Object parsedObj = parser.parse(new FileInputStream(new File(path)));

            StringBuilder result = new StringBuilder();
            result.append("KML文件解析结果:\n");

            // 检查解析结果的类型并相应处理
            if (parsedObj instanceof SimpleFeatureCollection) {
                // 如果是要素集合
                SimpleFeatureCollection features = (SimpleFeatureCollection) parsedObj;
                processFeatureCollection(features, result);
            } else if (parsedObj instanceof SimpleFeature) {
                // 如果是单个要素
                SimpleFeature feature = (SimpleFeature) parsedObj;
                processFeature(feature, result, 1);
                result.append("总计 1 个要素\n");
            } else {
                result.append("解析结果类型: ").append(parsedObj.getClass().getName()).append("\n");
            }

            return result.toString();
        } catch (Exception e) {
            return "解析KML文件出错: " + e.getMessage() + "\n" + getStackTraceAsString(e);
        }
    }

    @Override
    public String parseKMZ(String path) {
        try {
            StringBuilder result = new StringBuilder();
            result.append("KMZ文件解析结果:\n");

            // 处理 KMZ (ZIP 格式的 KML)
            try (ZipInputStream zis = new ZipInputStream(new FileInputStream(new File(path)))) {
                ZipEntry entry;
                while ((entry = zis.getNextEntry()) != null) {
                    if (entry.getName().toLowerCase().endsWith(".kml")) {
                        // 找到 KML 文件，使用 KML 解析器解析
                        Parser parser = new Parser(new KMLConfiguration());
                        Object parsedObj = parser.parse(zis);

                        result.append("KMZ中的KML文件: ").append(entry.getName()).append("\n");

                        // 检查解析结果的类型并相应处理
                        if (parsedObj instanceof SimpleFeatureCollection) {
                            // 如果是要素集合
                            SimpleFeatureCollection features = (SimpleFeatureCollection) parsedObj;
                            processFeatureCollection(features, result);
                        } else if (parsedObj instanceof SimpleFeature) {
                            // 如果是单个要素
                            SimpleFeature feature = (SimpleFeature) parsedObj;
                            processFeature(feature, result, 1);
                            result.append("总计 1 个要素\n");
                        } else {
                            result.append("解析结果类型: ").append(parsedObj.getClass().getName()).append("\n");
                        }

                        break; // 通常 KMZ 中只有一个主要的 KML 文件
                    }
                }
            }

            return result.toString();
        } catch (Exception e) {
            return "解析KMZ文件出错: " + e.getMessage() + "\n" + getStackTraceAsString(e);
        }
    }

    // 处理要素集合的辅助方法
    private void processFeatureCollection(SimpleFeatureCollection features, StringBuilder result) {
        try (SimpleFeatureIterator iterator = features.features()) {
            int count = 0;
            while (iterator.hasNext()) {
                count++;
                SimpleFeature feature = iterator.next();
                processFeature(feature, result, count);
            }
            result.append("总计 ").append(count).append(" 个要素\n");
        }
    }

    // 处理单个要素的辅助方法
    private void processFeature(SimpleFeature feature, StringBuilder result, int index) {
        result.append("要素 ").append(index).append(": ID=").append(feature.getID()).append("\n");

        if (feature.getDefaultGeometry() != null) {
            result.append("  几何类型: ").append(feature.getDefaultGeometry().getClass().getSimpleName()).append("\n");
        } else {
            result.append("  几何类型: 无\n");
        }

        // 输出属性
        feature.getProperties().forEach(property -> {
            if (!property.getName().toString().equals("the_geom")) {
                result.append("  属性: ").append(property.getName())
                      .append(" = ").append(property.getValue()).append("\n");
            }
        });
    }

    // 获取完整堆栈跟踪的辅助方法
    private String getStackTraceAsString(Exception e) {
        StringWriter sw = new StringWriter();
        PrintWriter pw = new PrintWriter(sw);
        e.printStackTrace(pw);
        return sw.toString();
    }
}
