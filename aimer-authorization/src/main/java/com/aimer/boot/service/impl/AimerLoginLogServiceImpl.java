/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/4/3 15:11
 */
package com.aimer.boot.service.impl;

import com.aimer.boot.dal.AimerUser;
import com.aimer.boot.dal.AimerLoginLog;
import com.aimer.boot.mapper.LoginLogMapper;
import com.aimer.boot.service.AimerLoginLogService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import org.springframework.stereotype.Service;

@Service
public class AimerLoginLogServiceImpl extends ServiceImpl<LoginLogMapper, AimerLoginLog> implements AimerLoginLogService {

    @Resource
    private LoginLogMapper loginLogMapper;

    /**
     * 插入登陆日志
     *
     * @param aimerLoginLog  用户日志实体
     * @return {@link AimerUser}
     */
    @Override
    public AimerLoginLog insert(AimerLoginLog aimerLoginLog) {
        loginLogMapper.insert(aimerLoginLog);
        return loginLogMapper.selectById(aimerLoginLog.getId());
    }

    /**
     * 清空全部日志
     *
     * @return int 删除条数
     */
    @Override
    public String deleteAllLoginLog() {
        int deleteCount = loginLogMapper.selectAll();
        loginLogMapper.deleteAll();
        return "共计删除{" + deleteCount + "}条数据";
    }
}
