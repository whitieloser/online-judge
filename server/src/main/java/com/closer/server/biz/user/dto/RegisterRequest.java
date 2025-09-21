package com.closer.server.biz.user.dto;


import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
public class RegisterRequest implements Serializable {

    @Serial
    private static final long serialVersionUID = 164725245951263063L;
    /**
     * 账号
     */
    private String account;

    /**
     * 密码
     */
    private String password;

    /**
     * 确认密码
     */
    private String checkPassword;
}
