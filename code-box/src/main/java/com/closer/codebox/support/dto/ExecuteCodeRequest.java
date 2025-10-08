package com.closer.codebox.support.dto;


import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.util.List;

@Data
public class ExecuteCodeRequest implements Serializable {
    @Serial
    private static final long serialVersionUID = 8464562416602382174L;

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
    private List<JudgeCase> testCases;

    /**
     * 判题配置
     */
    private JudgeConfig judgeConfig;
}
