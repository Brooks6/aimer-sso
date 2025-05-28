/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/5/28 14:15
 */
package com.aimer.boot.service.impl;

import com.aimer.boot.dal.AimerLog;
import com.aimer.boot.mapper.AimerLogMapper;
import com.aimer.boot.service.AimerLogService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Calendar;
import java.util.Date;
import java.util.List;

@Service
@Slf4j
@Transactional
public class AimerLogServiceImpl implements AimerLogService {

    @Autowired
    private AimerLogMapper aimerLogMapper;

    /**
     * 保存操作日志
     *
     * @param aimerLog 日志实体
     * @return boolean
     */
    @Override
    public boolean saveLog(AimerLog aimerLog) {
        try {
            int result = aimerLogMapper.insert(aimerLog);
            return result > 0;
        } catch (Exception e) {
            log.error("保存操作日志失败: {}", e.getMessage(), e);
            return false;
        }
    }

    /**
     * 根据ID查询日志
     *
     * @param id 日志ID
     * @return AimerLog
     */
    @Override
    @Transactional(readOnly = true)
    public AimerLog getLogById(Integer id) {
        try {
            return aimerLogMapper.selectById(id);
        } catch (Exception e) {
            log.error("根据ID查询日志失败: {}", e.getMessage(), e);
            return null;
        }
    }

    /**
     * 查询所有日志
     *
     * @return List<AimerLog>
     */
    @Override
    @Transactional(readOnly = true)
    public List<AimerLog> getAllLogs() {
        try {
            return aimerLogMapper.selectAll();
        } catch (Exception e) {
            log.error("查询所有日志失败: {}", e.getMessage(), e);
            return null;
        }
    }

    /**
     * 根据用户ID查询日志
     *
     * @param userId 用户ID
     * @return List<AimerLog>
     */
    @Override
    @Transactional(readOnly = true)
    public List<AimerLog> getLogsByUserId(Integer userId) {
        try {
            return aimerLogMapper.selectByUserId(userId);
        } catch (Exception e) {
            log.error("根据用户ID查询日志失败: {}", e.getMessage(), e);
            return null;
        }
    }

    /**
     * 根据模块查询日志
     *
     * @param module 模块名称
     * @return List<AimerLog>
     */
    @Override
    @Transactional(readOnly = true)
    public List<AimerLog> getLogsByModule(String module) {
        try {
            return aimerLogMapper.selectByModule(module);
        } catch (Exception e) {
            log.error("根据模块查询日志失败: {}", e.getMessage(), e);
            return null;
        }
    }

    /**
     * 根据操作类型查询日志
     *
     * @param operationType 操作类型
     * @return List<AimerLog>
     */
    @Override
    @Transactional(readOnly = true)
    public List<AimerLog> getLogsByOperationType(String operationType) {
        try {
            return aimerLogMapper.selectByOperationType(operationType);
        } catch (Exception e) {
            log.error("根据操作类型查询日志失败: {}", e.getMessage(), e);
            return null;
        }
    }

    /**
     * 根据时间范围查询日志
     *
     * @param startTime 开始时间
     * @param endTime   结束时间
     * @return List<AimerLog>
     */
    @Override
    @Transactional(readOnly = true)
    public List<AimerLog> getLogsByTimeRange(Date startTime, Date endTime) {
        try {
            return aimerLogMapper.selectByTimeRange(startTime, endTime);
        } catch (Exception e) {
            log.error("根据时间范围查询日志失败: {}", e.getMessage(), e);
            return null;
        }
    }

    /**
     * 分页查询日志
     *
     * @param page 页码
     * @param size 每页数量
     * @return List<AimerLog>
     */
    @Override
    @Transactional(readOnly = true)
    public List<AimerLog> getLogsByPage(int page, int size) {
        try {
            int offset = (page - 1) * size;
            return aimerLogMapper.selectByPage(offset, size);
        } catch (Exception e) {
            log.error("分页查询日志失败: {}", e.getMessage(), e);
            return null;
        }
    }

    /**
     * 删除指定天数之前的日志
     *
     * @param daysAgo 天数
     * @return int 删除数量
     */
    @Override
    public int deleteOldLogs(int daysAgo) {
        try {
            Calendar calendar = Calendar.getInstance();
            calendar.add(Calendar.DAY_OF_MONTH, -daysAgo);
            Date cutoffTime = calendar.getTime();

            int deleteCount = aimerLogMapper.deleteBeforeTime(cutoffTime);
            log.info("成功删除{}天前的操作日志，共删除{}条记录", daysAgo, deleteCount);
            return deleteCount;
        } catch (Exception e) {
            log.error("删除旧操作日志失败: {}", e.getMessage(), e);
            throw new RuntimeException("删除操作日志失败", e);
        }
    }

    /**
     * 删除所有日志
     *
     * @return int 删除数量
     */
    @Override
    public int deleteAllLogs() {
        try {
            int totalCount = aimerLogMapper.countAll();
            int deleteCount = aimerLogMapper.deleteAll();
            log.info("成功删除所有操作日志，删除记录数: {}", deleteCount);
            return deleteCount;
        } catch (Exception e) {
            log.error("删除所有操作日志失败: {}", e.getMessage(), e);
            throw new RuntimeException("删除操作日志失败", e);
        }
    }

    /**
     * 统计日志总数
     *
     * @return int 总数量
     */
    @Override
    @Transactional(readOnly = true)
    public int countAllLogs() {
        try {
            return aimerLogMapper.countAll();
        } catch (Exception e) {
            log.error("统计日志总数失败: {}", e.getMessage(), e);
            return 0;
        }
    }

    /**
     * 根据用户ID统计日志数量
     *
     * @param userId 用户ID
     * @return int 日志数量
     */
    @Override
    @Transactional(readOnly = true)
    public int countLogsByUserId(Integer userId) {
        try {
            return aimerLogMapper.countByUserId(userId);
        } catch (Exception e) {
            log.error("根据用户ID统计日志数量失败: {}", e.getMessage(), e);
            return 0;
        }
    }

    /**
     * 查询最新的N条日志
     *
     * @param limit 限制数量
     * @return List<AimerLog>
     */
    @Override
    @Transactional(readOnly = true)
    public List<AimerLog> getLatestLogs(int limit) {
        try {
            return aimerLogMapper.selectLatest(limit);
        } catch (Exception e) {
            log.error("查询最新日志失败: {}", e.getMessage(), e);
            return null;
        }
    }

    /**
     * 查询今日日志
     *
     * @return List<AimerLog>
     */
    @Override
    @Transactional(readOnly = true)
    public List<AimerLog> getTodayLogs() {
        try {
            return aimerLogMapper.selectToday();
        } catch (Exception e) {
            log.error("查询今日日志失败: {}", e.getMessage(), e);
            return null;
        }
    }

    /**
     * 查询错误日志
     *
     * @return List<AimerLog>
     */
    @Override
    @Transactional(readOnly = true)
    public List<AimerLog> getErrorLogs() {
        try {
            return aimerLogMapper.selectErrorLogs();
        } catch (Exception e) {
            log.error("查询错误日志失败: {}", e.getMessage(), e);
            return null;
        }
    }
}
