package com.closer.server.biz.user.service;


import com.closer.server.biz.user.entity.UserRole;
import com.mybatisflex.core.service.IService;

public interface UserRoleService extends IService<UserRole> {

    /**
     * 保存用户角色关系
     * @param userId 用户id
     * @param roleId 角色id
     * @return 保存结果
     */
    boolean saveUserRole(Long userId, Long roleId);


}
