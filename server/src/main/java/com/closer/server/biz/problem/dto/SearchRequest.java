package com.closer.server.biz.problem.dto;


import com.closer.server.support.common.PageRequest;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
public class SearchRequest extends PageRequest implements Serializable {
    @Serial
    private static final long serialVersionUID = 8591935728720921437L;

    /**
     * 题目标题
     */
    private String title;

    /**
     * 题目难度 0-简单 1-中等 2-困难
     */
    private Integer difficulty;
}
