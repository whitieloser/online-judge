package com.closer.server.mapper.user;

import com.mybatisflex.core.BaseMapper;
import com.closer.server.biz.user.entity.Role;
import com.mybatisflex.core.query.QueryWrapper;

/**
 * 角色 映射层。
 *
 * @author closer
 */
public interface RoleMapper extends BaseMapper<Role> {

    /**
     * 根据角色编码获取角色id
     * @param roleCode 角色编码
     * @return 角色id
     */
    default Long getRoleId(String roleCode){
        var query = new QueryWrapper().eq("code", roleCode);
        return selectOneByQuery(query).getId();
    }

}
