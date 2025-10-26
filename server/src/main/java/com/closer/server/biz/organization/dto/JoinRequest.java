package com.closer.server.biz.organization.dto;


import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

/**
 * 加入组织请求参数
 *
 * @author closer
 */
@Data
public class JoinRequest implements Serializable {
    @Serial
    private static final long serialVersionUID = 4893864517277247333L;

    /**
     * 用户ID
     */
    private Long userId;

    /**
     * 组织ID
     */
    private Long organizationId;
}
