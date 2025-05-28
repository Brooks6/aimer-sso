/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/4/3 15:10
 */
package com.aimer.boot.mapper;

import com.aimer.boot.dal.AimerLoginLog;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

@Mapper
public interface LoginLogMapper extends BaseMapper<AimerLoginLog> {
    @Delete("DELETE FROM login_log")
    void deleteAll();

    @Select("SELECT count(*) FROM login_log")
    int selectAll();
}
