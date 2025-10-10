package com.closer.codebox.support.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class JudgeInfo {

    /**
     * 运行结果
     */
    private String message;

    /**
     * 运行内存
     */
    private Long memory;

    /**
     * 运行时间
     */
    private Long time;
}
