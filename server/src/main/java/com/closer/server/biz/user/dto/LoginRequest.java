package com.closer.server.biz.user.dto;


import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
public class LoginRequest implements Serializable {
    @Serial
    private static final long serialVersionUID = -4617394970019235642L;

    /**
     * 账号
     */
    private String account;

    /**
     * 密码
     */
    private String password;
}
