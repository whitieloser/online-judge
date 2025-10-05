package com.closer.server.biz.codebox.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JudgeContext {

    /**
     * 提交代码
     */
    private String code;

    /**
     * 语言
     */
    private String language;

    /**
     * 测试用例
     */
    private String TestCases;

}
