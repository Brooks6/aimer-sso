/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/5/28 14:16
 */
package com.aimer.boot.dal;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AimerLog {

    /**
     * 主键
     */
    private Integer id;

    /**
     * 用户ID
     */
    private Integer userId;

    /**
     * 用户名称
     */
    private String username;

    /**
     * 模块
     */
    private String module;

    /**
     * 操作类型
     */
    private String operationType;

    /**
     * 描述
     */
    private String des;

    /**
     * 参数
     */
    private String params;

    /**
     * IP地址
     */
    private String ip;

    /**
     * 操作时间
     */
    private Date operationTime;

    /**
     * toString方法，用于日志输出
     */
    @Override
    public String toString() {
        return "AimerLog{" +
                "id=" + id +
                ", userId=" + userId +
                ", username='" + username + '\'' +
                ", module='" + module + '\'' +
                ", operationType='" + operationType + '\'' +
                ", des='" + des + '\'' +
                ", params='" + (params != null && params.length() > 100 ?
                params.substring(0, 100) + "..." : params) + '\'' +
                ", ip='" + ip + '\'' +
                ", operationTime=" + operationTime +
                '}';
    }

    /**
     * 设置参数并自动截断
     */
    public void setParamsWithTruncation(String params) {
        if (params != null && params.length() > 4000) {
            this.params = params.substring(0, 4000) + "...[截断]";
        } else {
            this.params = params;
        }
    }

    /**
     * 设置描述并自动截断
     */
    public void setDesWithTruncation(String des) {
        if (des != null && des.length() > 128) {
            this.des = des.substring(0, 128) + "...";
        } else {
            this.des = des;
        }
    }
}
