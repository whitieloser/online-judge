CREATE TABLE `user`(
        id              bigint          auto_increment              comment 'ID' ,
        account         varchar(32)                                 not null comment '账号',
        password        varchar(1024)                               not null comment '密码',
        name            varchar(64)                                 null comment '用户昵称',
        gender          tinyint         default 0                   not null comment '用户性别 0-男 1-女',
        profile         varchar(512)                                null comment '用户简介',
        email           varchar(254)                                null comment '用户邮箱',
        create_time     datetime        default CURRENT_TIMESTAMP   not null comment '创建时间',
        update_time     datetime        default CURRENT_TIMESTAMP   not null on update CURRENT_TIMESTAMP comment '更新时间',
        is_delete       tinyint         default 0                   not null comment '是否删除',
        PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户';

-- 用户统计表
CREATE TABLE `user_statistics` (
        id              bigint          auto_increment comment 'ID',
        user_id         bigint          not null comment '用户ID',
        solved          bigint          default 0 not null comment '解决题目数',
        submit          bigint          default 0 not null comment '提交题目数',
        create_time     datetime        default CURRENT_TIMESTAMP   not null comment '创建时间',
        update_time     datetime        default CURRENT_TIMESTAMP   not null on update CURRENT_TIMESTAMP comment '更新时间',
        is_delete       tinyint         default 0                   not null comment '是否删除',
        PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户解题统计';

-- 权限表
CREATE TABLE `role` (
        id              bigint          auto_increment              comment 'ID',
        name            varchar(128)    COLLATE utf8mb4_general_ci  not null COMMENT '角色名',
        code            varchar(128)                                not null comment '角色编码',
        create_time     datetime        default CURRENT_TIMESTAMP   not null comment '创建时间',
        update_time     datetime        default CURRENT_TIMESTAMP   not null on update CURRENT_TIMESTAMP comment '更新时间',
        PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='角色';

-- 用户权限表
CREATE TABLE `user_role` (
         id              bigint          auto_increment comment 'ID',
         user_id         bigint                                      NOT NULL COMMENT '用户ID',
         role_id         bigint                                      NOT NULL COMMENT '角色ID',
         create_time     datetime        default CURRENT_TIMESTAMP   not null comment '创建时间',
         update_time     datetime        default CURRENT_TIMESTAMP   not null on update CURRENT_TIMESTAMP comment '更新时间',
         is_delete       tinyint         default 0                   not null comment '是否删除',
         PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='用户拥有角色';
