package com.closer.server.biz.problem.dto.vo;


import com.closer.server.biz.problem.dto.JudgeConfig;
import com.mybatisflex.annotation.Column;
import com.mybatisflex.core.handler.Fastjson2TypeHandler;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
public class ProblemVO implements Serializable {
    @Serial
    private static final long serialVersionUID = -772205183613729830L;

    /**
     * 题目ID
     */
    private Long id;

    /**
     * 题目标题
     */
    private String title;

    /**
     * 题目描述
     */
    private String description;

    /**
     * 题目难度 0-简单 1-中等 2-困难
     */
    private Integer difficulty;

    /**
     * 判题配置（json 对象）
     */
    @Column(typeHandler = Fastjson2TypeHandler.class)
    private JudgeConfig judgeConfig;

    /**
     * 输入描述
     */
    private String inputDescription;

    /**
     * 输出描述
     */
    private String outputDescription;

    /**
     * 样例输入
     */
    private String sampleInput;

    /**
     * 样例输出
     */
    private String sampleOutput;

    /**
     * 题目提示
     */
    private String hint;

    /**
     * 提交次数
     */
    private Long submissionCount;

    /**
     * 通过次数
     */
    private Long acceptedCount;

}
