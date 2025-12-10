/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/5/28 14:23
 */
package com.aimer.boot.mapper;

import com.aimer.boot.dal.AimerLog;
import org.apache.ibatis.annotations.*;
import java.util.Date;
import java.util.List;

@Mapper
public interface AimerLogMapper {

    /**
     * 插入操作日志
     *
     * @param aimerLog 日志实体
     * @return int 影响行数
     */
    @Insert("INSERT INTO aimer_log(user_id, username, module, operation_type, des, params, ip, operation_time) " +
            "VALUES(#{userId}, #{username}, #{module}, #{operationType}, #{des}, #{params}, #{ip}, #{operationTime})")
    @Options(useGeneratedKeys = true, keyProperty = "id")
    int insert(AimerLog aimerLog);

    /**
     * 根据ID查询日志
     *
     * @param id 日志ID
     * @return AimerLog
     */
    @Select("SELECT * FROM aimer_log WHERE id = #{id}")
    AimerLog selectById(Integer id);

    /**
     * 查询所有日志
     *
     * @return List<AimerLog>
     */
    @Select("SELECT * FROM aimer_log ORDER BY operation_time DESC")
    List<AimerLog> selectAll();

    /**
     * 根据用户ID查询日志
     *
     * @param userId 用户ID
     * @return List<AimerLog>
     */
    @Select("SELECT * FROM aimer_log WHERE user_id = #{userId} ORDER BY operation_time DESC")
    List<AimerLog> selectByUserId(Integer userId);

    /**
     * 根据模块查询日志
     *
     * @param module 模块名称
     * @return List<AimerLog>
     */
    @Select("SELECT * FROM aimer_log WHERE module = #{module} ORDER BY operation_time DESC")
    List<AimerLog> selectByModule(String module);

    /**
     * 根据操作类型查询日志
     *
     * @param operationType 操作类型
     * @return List<AimerLog>
     */
    @Select("SELECT * FROM aimer_log WHERE operation_type = #{operationType} ORDER BY operation_time DESC")
    List<AimerLog> selectByOperationType(String operationType);

    /**
     * 根据时间范围查询日志
     *
     * @param startTime 开始时间
     * @param endTime   结束时间
     * @return List<AimerLog>
     */
    @Select("SELECT * FROM aimer_log WHERE operation_time BETWEEN #{startTime} AND #{endTime} ORDER BY operation_time DESC")
    List<AimerLog> selectByTimeRange(@Param("startTime") Date startTime, @Param("endTime") Date endTime);

    /**
     * 分页查询日志
     *
     * @param offset 偏移量
     * @param size   每页数量
     * @return List<AimerLog>
     */
    @Select("SELECT * FROM aimer_log ORDER BY operation_time DESC LIMIT #{offset}, #{size}")
    List<AimerLog> selectByPage(@Param("offset") int offset, @Param("size") int size);

    /**
     * 删除指定时间之前的日志
     *
     * @param beforeTime 时间节点
     * @return int 删除数量
     */
    @Delete("DELETE FROM aimer_log WHERE operation_time < #{beforeTime}")
    int deleteBeforeTime(Date beforeTime);

    /**
     * 根据ID删除日志
     *
     * @param id 日志ID
     * @return int 影响行数
     */
    @Delete("DELETE FROM aimer_log WHERE id = #{id}")
    int deleteById(Integer id);

    /**
     * 根据用户ID删除日志
     *
     * @param userId 用户ID
     * @return int 删除数量
     */
    @Delete("DELETE FROM aimer_log WHERE user_id = #{userId}")
    int deleteByUserId(Integer userId);

    /**
     * 删除所有日志
     *
     * @return int 删除数量
     */
    @Delete("DELETE FROM aimer_log")
    int deleteAll();

    /**
     * 统计日志总数
     *
     * @return int 总数量
     */
    @Select("SELECT COUNT(*) FROM aimer_log")
    int countAll();

    /**
     * 根据用户ID统计日志数量
     *
     * @param userId 用户ID
     * @return int 日志数量
     */
    @Select("SELECT COUNT(*) FROM aimer_log WHERE user_id = #{userId}")
    int countByUserId(Integer userId);

    /**
     * 查询最新的N条日志
     *
     * @param limit 限制数量
     * @return List<AimerLog>
     */
    @Select("SELECT * FROM aimer_log ORDER BY operation_time DESC LIMIT #{limit}")
    List<AimerLog> selectLatest(@Param("limit") int limit);

    /**
     * 查询今日日志
     *
     * @return List<AimerLog>
     */
    @Select("SELECT * FROM aimer_log WHERE DATE(operation_time) = CURDATE() ORDER BY operation_time DESC")
    List<AimerLog> selectToday();

    /**
     * 查询包含错误的日志
     *
     * @return List<AimerLog>
     */
    @Select("SELECT * FROM aimer_log WHERE des LIKE '%[执行失败%' ORDER BY operation_time DESC")
    List<AimerLog> selectErrorLogs();
}
