package com.closer.codebox.support.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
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
