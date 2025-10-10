package com.closer.server.biz.submission.dto;


import com.closer.server.support.common.PageRequest;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
public class SearchRequest extends PageRequest implements Serializable {
    @Serial
    private static final long serialVersionUID = 4941723664268167921L;

    /**
     * 题目ID
     */
    private Long problemId;

    /**
     * 提交用户ID
     */
    private Long userId;

    /**
     * 编程语言
     */
    private String language;
}
