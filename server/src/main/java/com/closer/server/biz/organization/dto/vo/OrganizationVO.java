package com.closer.server.biz.organization.dto.vo;

import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
public class OrganizationVO implements Serializable {
    @Serial
    private static final long serialVersionUID = 6669342911364872047L;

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

    /**
     * 创建者用户ID
     */
    private Long creatorId;

    /**
     * 当前成员数
     */
    private Integer currentMembers;

    /**
     * 创建时间
     */
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    private LocalDateTime updateTime;
}
