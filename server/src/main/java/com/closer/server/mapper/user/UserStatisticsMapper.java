package com.closer.server.mapper.user;

import com.mybatisflex.core.BaseMapper;
import com.closer.server.biz.user.entity.UserStatistics;
import com.mybatisflex.core.query.QueryWrapper;

/**
 * 用户解题统计 映射层。
 *
 * @author closer
 */
public interface UserStatisticsMapper extends BaseMapper<UserStatistics> {

    /**
     * 根据用户id删除
     * @param id 用户id
     */
    default void deleteByUserId(Long id) {
        var queryWrapper = QueryWrapper.create().eq("user_id",id);
        deleteByQuery(queryWrapper);
    }
}
