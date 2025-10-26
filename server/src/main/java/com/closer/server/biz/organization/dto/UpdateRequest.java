package com.closer.server.biz.organization.dto;


import com.mybatisflex.annotation.Id;
import com.mybatisflex.annotation.KeyType;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
public class UpdateRequest implements Serializable {
    @Serial
    private static final long serialVersionUID = 3312800587205525038L;

    /**
     * 组织ID
     */
    private Long id;

    /**
     * 组织名称
     */
    private String name;

    /**
     * 组织描述
     */
    private String description;

}
