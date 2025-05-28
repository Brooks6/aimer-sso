/**
 * @author: Hongzhang Liu
 * @description
 * @date 2025/4/3 15:10
 */
package com.aimer.boot.service;

import com.aimer.boot.dal.AimerUser;
import com.aimer.boot.dal.AimerLoginLog;
import com.baomidou.mybatisplus.extension.service.IService;

public interface AimerLoginLogService extends IService<AimerLoginLog> {

    /**
     * 插入登陆日志
     *
     * @param aimerLoginLog  用户日志实体
     * @return {@link AimerUser}
     */
    public AimerLoginLog insert(AimerLoginLog aimerLoginLog);

    /**
     * 清空全部日志
     *
     * @return int 删除条数
     */
    public String deleteAllLoginLog();
}
