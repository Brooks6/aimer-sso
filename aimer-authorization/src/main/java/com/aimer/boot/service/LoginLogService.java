/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/4/3 15:10
 */
package com.aimer.boot.service;

import com.aimer.boot.dal.AimerUser;
import com.aimer.boot.dal.LoginLog;
import com.aimer.boot.dal.LoginResponse;
import com.aimer.boot.utils.CommonResult;
import com.baomidou.mybatisplus.extension.service.IService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public interface LoginLogService extends IService<LoginLog> {

    /**
     * 插入登陆日志
     *
     * @param loginLog  用户日志实体
     * @return {@link AimerUser}
     */
    public LoginLog insert(LoginLog loginLog);

    /**
     * 清空全部日志
     *
     * @return int 删除条数
     */
    public String deleteAllLoginLog();
}
