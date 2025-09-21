package com.closer.server.biz.user.dto;


import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
public class UpdateByAdminRequest implements Serializable {
    @Serial
    private static final long serialVersionUID = 519549792692100405L;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 用户昵称
     */
    private String name;

    /**
     * 用户性别 0-男 1-女
     */
    private Integer gender;

    /**
     * 用户简介
     */
    private String profile;

    /**
     * 用户邮箱
     */
    private String email;

    /**
     * 用户权限
     */
    private String role;
}
