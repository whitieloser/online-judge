-- 组织表
CREATE TABLE `organization` (
                                id              bigint          auto_increment comment '组织ID',
                                name            varchar(128)    not null comment '组织名称',
                                description     text            null comment '组织描述',
                                creator_id      bigint          not null comment '创建者用户ID',
                                current_members     int         default 1 null comment '当前成员数',
                                status          tinyint         default 1 not null comment '组织状态 0-禁用 1-启用',
                                create_time     datetime        default CURRENT_TIMESTAMP not null comment '创建时间',
                                update_time     datetime        default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '更新时间',
                                is_delete       tinyint         default 0 not null comment '是否删除',
                                PRIMARY KEY (id),
                                KEY idx_creator (creator_id),
                                KEY idx_status (status),
                                KEY idx_create_time (create_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='组织表';

-- 组织成员表
CREATE TABLE `organization_member` (
                                       id              bigint          auto_increment comment 'ID',
                                       organization_id bigint          not null comment '组织ID',
                                       user_id         bigint          not null comment '用户ID',
                                       join_time       datetime        default CURRENT_TIMESTAMP not null comment '加入时间',
                                       create_time     datetime        default CURRENT_TIMESTAMP not null comment '创建时间',
                                       update_time     datetime        default CURRENT_TIMESTAMP not null on update CURRENT_TIMESTAMP comment '更新时间',
                                       is_delete       tinyint         default 0 not null comment '是否删除',
                                       PRIMARY KEY (id),
                                       UNIQUE KEY uk_org_user (organization_id, user_id),
                                       KEY idx_user_org (user_id, organization_id),
                                       KEY idx_join_time (join_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='组织成员表';