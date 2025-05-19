/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/4/3 15:11
 */
package com.aimer.boot.service.impl;

import com.aimer.boot.dal.AimerUser;
import com.aimer.boot.mapper.AimerUserMapper;
import com.aimer.boot.service.AimerUserService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

@Service
public class AimerUserServiceImpl extends ServiceImpl<AimerUserMapper, AimerUser> implements AimerUserService {
    // 实现接口中的其他方法（如果有）
}
