package com.closer.server.biz.codebox.dto;

import lombok.Data;

/**
 * 判题信息（结果）
 */
@Data
public class JudgeInfo {

    /**
     * 运行结果
     */
    private String message;

    /**
     * 运行内存
     */
    private String memory;

    /**
     * 运行时间
     */
    private String time;
}
