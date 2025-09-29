package com.closer.server.biz.user.dto;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
public class AddRequest implements Serializable {

    @Serial
    private static final long serialVersionUID = -7845561298150381757L;
    /**
     * 账号
     */
    private String account;

    /**
     * 密码
     */
    private String password;
}
