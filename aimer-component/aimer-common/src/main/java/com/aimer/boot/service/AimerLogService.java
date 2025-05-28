/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/5/28 14:14
 */
package com.aimer.boot.service;

import com.aimer.boot.dal.AimerLog;
import java.util.Date;
import java.util.List;

public interface AimerLogService {

    /**
     * 保存操作日志
     *
     * @param aimerLog 日志实体
     * @return boolean
     */
    boolean saveLog(AimerLog aimerLog);

    /**
     * 根据ID查询日志
     *
     * @param id 日志ID
     * @return AimerLog
     */
    AimerLog getLogById(Integer id);

    /**
     * 查询所有日志
     *
     * @return List<AimerLog>
     */
    List<AimerLog> getAllLogs();

    /**
     * 根据用户ID查询日志
     *
     * @param userId 用户ID
     * @return List<AimerLog>
     */
    List<AimerLog> getLogsByUserId(Integer userId);

    /**
     * 根据模块查询日志
     *
     * @param module 模块名称
     * @return List<AimerLog>
     */
    List<AimerLog> getLogsByModule(String module);

    /**
     * 根据操作类型查询日志
     *
     * @param operationType 操作类型
     * @return List<AimerLog>
     */
    List<AimerLog> getLogsByOperationType(String operationType);

    /**
     * 根据时间范围查询日志
     *
     * @param startTime 开始时间
     * @param endTime   结束时间
     * @return List<AimerLog>
     */
    List<AimerLog> getLogsByTimeRange(Date startTime, Date endTime);

    /**
     * 分页查询日志
     *
     * @param page 页码
     * @param size 每页数量
     * @return List<AimerLog>
     */
    List<AimerLog> getLogsByPage(int page, int size);

    /**
     * 删除指定天数之前的日志
     *
     * @param daysAgo 天数
     * @return int 删除数量
     */
    int deleteOldLogs(int daysAgo);

    /**
     * 删除所有日志
     *
     * @return int 删除数量
     */
    int deleteAllLogs();

    /**
     * 统计日志总数
     *
     * @return int 总数量
     */
    int countAllLogs();

    /**
     * 根据用户ID统计日志数量
     *
     * @param userId 用户ID
     * @return int 日志数量
     */
    int countLogsByUserId(Integer userId);

    /**
     * 查询最新的N条日志
     *
     * @param limit 限制数量
     * @return List<AimerLog>
     */
    List<AimerLog> getLatestLogs(int limit);

    /**
     * 查询今日日志
     *
     * @return List<AimerLog>
     */
    List<AimerLog> getTodayLogs();

    /**
     * 查询错误日志
     *
     * @return List<AimerLog>
     */
    List<AimerLog> getErrorLogs();
}
