package com.closer.server.biz.user.dto;


import com.closer.server.support.common.PageRequest;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.io.Serializable;

@EqualsAndHashCode(callSuper = true)
@Data
public class SearchRequest extends PageRequest implements Serializable {
    @Serial
    private static final long serialVersionUID = 7919376286916612275L;

    /**
     * 用户ID
     */
    private Long id;

    /**
     * 账号
     */
    private String account;

    /**
     * 用户性别 0-男 1-女
     */
    private Integer gender;
}
