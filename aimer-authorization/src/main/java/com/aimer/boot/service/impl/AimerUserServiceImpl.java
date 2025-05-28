/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/4/3 15:11
 */
package com.aimer.boot.service.impl;

import com.aimer.boot.dal.AimerUser;
import com.aimer.boot.dal.AimerLoginLog;
import com.aimer.boot.dal.LoginResponse;
import com.aimer.boot.enu.ErrorCode;
import com.aimer.boot.mapper.AimerUserMapper;
import com.aimer.boot.mapper.LoginLogMapper;
import com.aimer.boot.service.AimerUserService;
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
public class AimerUserServiceImpl extends ServiceImpl<AimerUserMapper, AimerUser> implements AimerUserService {

    @Resource
    private AimerUserMapper aimerUserMapper;

    @Resource
    private LoginLogMapper loginLogMapper;

    @Resource
    private JwtTokenUtils jwtTokenUtils;

    /**
     * @param user  注册用户实体信息
     * @return {@link AimerUser}
     */
    @Override
    public AimerUser register(AimerUser user) {
        // 复制用户基本信息
        AimerUser aimerUser = new AimerUser();
        BeanUtils.copyProperties(user, aimerUser);
        // 加密密码
        aimerUser.setPassword(AESUtil.encrypt(user.getPassword()));
        // 设置系统字段
        Date now = new Date();
        aimerUser.setCreateTime(now);
        aimerUser.setUpdateTime(now);
        aimerUser.setLastLoginTime(now);
        aimerUser.setLastLoginIp(null);
        aimerUser.setIsDeleted(0);
        aimerUser.setIsActivation(0);
        // 保存用户并返回
        aimerUserMapper.insert(aimerUser);
        return aimerUserMapper.selectById(aimerUser.getId());
    }

    /**
     * 逻辑删/恢复
     *
     * @param id  用户id
     * @return {@link AimerUser}
     */
    @Override
    public String logicDelete(Long id) {
        // 先查询用户是否存在
        AimerUser user = aimerUserMapper.selectById(id);
        if (user == null) {
            ExceptionUtils.throwServiceException(ErrorCode.DATA_NOT_FOUND, ErrorCode.DATA_NOT_FOUND.getMessage());
        }
        // 执行逻辑删除/恢复
        UpdateWrapper<AimerUser> updateWrapper = new UpdateWrapper<>();
        if(user.getIsDeleted() == 0){
            updateWrapper.eq("id", id).set("is_deleted", 1);
            user.setIsDeleted(1);
        }else {
            updateWrapper.eq("id", id).set("is_deleted", 0);
            user.setIsDeleted(0);
        }
        aimerUserMapper.update(null, updateWrapper);
        return "操作成功！";
    }

    @Override
    public String realDelete(Long id) {
        // 先查询用户是否存在
        AimerUser user = aimerUserMapper.selectById(id);
        if (user == null) {
            ExceptionUtils.throwServiceException(ErrorCode.DATA_NOT_FOUND, ErrorCode.DATA_NOT_FOUND.getMessage());
        }
        // 执行真实逻辑删除
        aimerUserMapper.deleteById(user.getId());
        return "删除成功！";
    }

    /**
     * @param account   同时支持邮箱和手机号作为登陆账号
     * @param password  明文密码
     * @return {@link CommonResult}
     */
    @Override
    public LoginResponse login(String account, String password,HttpServletRequest request, HttpServletResponse response) {
        // 非空判断
        if(StringUtils.isEmpty(account) || StringUtils.isEmpty(password)){
            ExceptionUtils.throwServiceException(ErrorCode.PARAM_ERROR, ErrorCode.PARAM_ERROR.getMessage());
        }
        // 判断邮箱或手机
        AimerUser user = null;
        // 邮箱
        if(account.contains("@")){
            user = aimerUserMapper.selectOne(new QueryWrapper<AimerUser>().eq("email", account));
        }else {
            user = aimerUserMapper.selectOne(new QueryWrapper<AimerUser>().eq("mobile", account));
        }
        // 用户不存在要进行提示，抛出异常
        if(user == null){
            ExceptionUtils.throwServiceException(ErrorCode.USER_NOT_FOUND, ErrorCode.USER_NOT_FOUND.getMessage());
        }
        // 如果用户处于禁用状态
        if(user.getIsActivation() == 0){
            ExceptionUtils.throwServiceException(ErrorCode.ACCOUNT_LOCKED, ErrorCode.ACCOUNT_LOCKED.getMessage());
        }
        // 判断密码是否正确
        if(!AESUtil.encrypt(password).equals(user.getPassword())){
            ExceptionUtils.throwServiceException(500, "登陆信息错误！");
        }
        // 生成新token
        String newAccessToken = jwtTokenUtils.generateAccessToken(user);
        String newRefreshToken = jwtTokenUtils.generateRefreshToken(user);
        // 更新基础信息
        String lastLoginIp = getClientIp(request);
        Date updateTime = new Date();
        Date lastLoginTime = updateTime;
        aimerUserMapper.update(new UpdateWrapper<AimerUser>()
                .set("last_login_ip", lastLoginIp)
                .set("update_time", updateTime)
                .set("last_login_time", lastLoginTime)
                .eq("id", user.getId()));
        // 清除敏感信息
        user.setPassword(null);
        // 记录登陆日志
        insertLoginLog(user, lastLoginIp, lastLoginTime);
        return LoginResponse.builder()
                .accessToken(newAccessToken)
                .refreshToken(newRefreshToken)
                .tokenType("Bearer")
                .expiresIn(12 * 60 * 60 * 1000L)
                .userInfo(user)
                .loginTime(new Date())
                .build();
    }

    /**
     * 插入登陆日志
     *
     * @param user  登陆用户信息
     * @param lastLoginTime 最后登陆时间
     */
    private void insertLoginLog(AimerUser user, String lastLoginIp, Date lastLoginTime) {
        AimerLoginLog aimerLoginLog = new AimerLoginLog();
        aimerLoginLog.setUserId(user.getId());
        aimerLoginLog.setUsername(user.getUsername());
        aimerLoginLog.setEmail(user.getEmail());
        aimerLoginLog.setMobile(user.getMobile());
        aimerLoginLog.setIp(lastLoginIp);
        aimerLoginLog.setTime(lastLoginTime);
        loginLogMapper.insert(aimerLoginLog);
    }

    /**
     * 获取客户端IP
     *
     * @param request   请求
     * @return {@link String}
     */
    private String getClientIp(HttpServletRequest request) {
        String xForwardedFor = request.getHeader("X-Forwarded-For");
        if (!StringUtils.isBlank(xForwardedFor)) {
            return xForwardedFor.split(",")[0].trim();
        }

        String xRealIp = request.getHeader("X-Real-IP");
        if (!StringUtils.isBlank(xRealIp)) {
            return xRealIp;
        }
        return request.getRemoteAddr();
    }
}
