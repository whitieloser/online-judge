package com.closer.server.biz.organization.dto;


import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
public class LeaveRequest implements Serializable {
    @Serial
    private static final long serialVersionUID = 5127662710658437404L;

    /**
     * 用户id
     */
    private Long id;

    /**
     * 组织id
     */
    private Long organizationId;
}
