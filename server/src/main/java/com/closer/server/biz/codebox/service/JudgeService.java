package com.closer.server.biz.codebox.service;


public interface JudgeService {

    /**
     * 执行判题
     * @param problemId 题目ID
     * @param code 代码
     * @param language 语言
     */
    void doJudge(Long questionSubmitId,Long problemId, String code, String language);
}
