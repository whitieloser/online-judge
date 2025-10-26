package com.closer.server.biz.organization.dto;


import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
public class CreateRequest implements Serializable {
    @Serial
    private static final long serialVersionUID = -7077952625205748404L;

    /**
     * 组织名称
     */
    private String name;

    /**
     * 组织描述
     */
    private String description;

    /**
     * 创建者用户ID
     */
    private Long creatorId;

}
