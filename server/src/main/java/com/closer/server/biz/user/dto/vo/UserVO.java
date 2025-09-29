package com.closer.server.biz.user.dto.vo;


import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class UserVO implements Serializable {
    @Serial
    private static final long serialVersionUID = 133385074353859524L;

    /**
     * 用户ID
     */
    private Long id;

    /**
     * 账号
     */
    private String account;

    /**
     * 用户权限
     */
    private String role;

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
     * 解决题目数
     */
    private Long solved;

    /**
     * 提交题目数
     */
    private Long submit;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;

}
