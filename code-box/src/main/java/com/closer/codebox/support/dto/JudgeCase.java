package com.closer.codebox.support.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class JudgeCase {

    /**
     * 输入用例
     */
    private String input;
    /**
     * 输出用例
     */
    private String output;
}
