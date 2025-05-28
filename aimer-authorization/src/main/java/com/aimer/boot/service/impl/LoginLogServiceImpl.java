/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/4/3 15:11
 */
package com.aimer.boot.service.impl;

import com.aimer.boot.dal.AimerUser;
import com.aimer.boot.dal.LoginLog;
import com.aimer.boot.dal.LoginResponse;
import com.aimer.boot.enu.ErrorCode;
import com.aimer.boot.mapper.AimerUserMapper;
import com.aimer.boot.mapper.LoginLogMapper;
import com.aimer.boot.service.AimerUserService;
import com.aimer.boot.service.LoginLogService;
import com.aimer.boot.utils.*;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.UpdateWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import jakarta.annotation.Resource;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;

import java.util.Date;

@Service
public class LoginLogServiceImpl extends ServiceImpl<LoginLogMapper, LoginLog> implements LoginLogService {

    @Resource
    private LoginLogMapper loginLogMapper;

    /**
     * 插入登陆日志
     *
     * @param loginLog  用户日志实体
     * @return {@link AimerUser}
     */
    @Override
    public LoginLog insert(LoginLog loginLog) {
        loginLogMapper.insert(loginLog);
        return loginLogMapper.selectById(loginLog.getId());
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
