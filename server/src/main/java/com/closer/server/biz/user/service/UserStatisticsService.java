package com.closer.server.biz.user.service;

import com.mybatisflex.core.service.IService;
import com.closer.server.biz.user.entity.UserStatistics;

/**
 * 用户解题统计 服务层。
 *
 * @author closer
 */
public interface UserStatisticsService extends IService<UserStatistics> {

    /**
     * 保存用户解题统计
     *
     * @param userId 用户id
     * @return 保存结果
     */
    boolean saveStatistics(Long userId);
}
