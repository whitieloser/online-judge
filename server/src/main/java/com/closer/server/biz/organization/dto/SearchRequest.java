package com.closer.server.biz.organization.dto;


import com.closer.server.support.common.PageRequest;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serial;
import java.io.Serializable;

@EqualsAndHashCode(callSuper = true)
@Data
public class SearchRequest extends PageRequest implements Serializable {
    @Serial
    private static final long serialVersionUID = 7911435193735486655L;

    /**
     * 组织名称
     */
    private String name;

    /**
     * 组织状态 0-禁用 1-启用
     */
    private Integer status;
}
