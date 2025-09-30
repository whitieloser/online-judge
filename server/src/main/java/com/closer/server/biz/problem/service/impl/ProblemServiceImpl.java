package com.closer.server.biz.problem.service.impl;

import com.closer.server.biz.problem.dto.AddProblemRequest;
import com.closer.server.biz.problem.dto.UpdateProblemRequest;
import com.closer.server.biz.problem.entity.TestCase;
import com.closer.server.biz.problem.service.TestCaseService;
import com.closer.server.biz.problem.validator.ProblemValidator;
import com.closer.server.support.exception.ErrorCode;
import com.closer.server.support.exception.ThrowUtils;
import com.google.gson.Gson;
import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.closer.server.biz.problem.entity.Problem;
import com.closer.server.mapper.problem.ProblemMapper;
import com.closer.server.biz.problem.service.ProblemService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 题目表 服务层实现。
 *
 * @author closer
 */
@Service
public class ProblemServiceImpl extends ServiceImpl<ProblemMapper, Problem>  implements ProblemService{

    private final ProblemValidator validator;

    private final TestCaseService caseService;

    private final Gson gson;


    public ProblemServiceImpl(ProblemValidator validator, TestCaseService caseService, Gson gson) {
        this.validator = validator;
        this.caseService = caseService;
        this.gson = gson;
    }

    @Override
    @Transactional
    public long add(AddProblemRequest params) {
        validator.validate(params);
        var problem = Problem.builder()
                .title(params.getTitle())
                .description(params.getDescription())
                .difficulty(params.getDifficulty())
                .judgeConfig(gson.toJson(params.getJudgeConfig()))
                .inputDescription(params.getInputDescription())
                .outputDescription(params.getOutputDescription())
                .sampleInput(params.getSampleInput() != null ? params.getSampleInput() : null)
                .sampleOutput(params.getSampleOutput() != null ? params.getSampleOutput() : null)
                .hint(params.getHint()!= null ? params.getHint() : null)
                .createdUserId(params.getCreatedUserId())
                .build();
        this.save(problem);
        var testCases = TestCase.builder()
                .problemId(problem.getId())
                .testCase(gson.toJson(params.getJudgeCases()))
                .build();
        var result = caseService.save(testCases); 
        ThrowUtils.throwIf(!result, ErrorCode.SYSTEM_ERROR,"测试样例数据库操作失败");
        return problem.getId();
    }

    @Override
    public boolean delete(Long id) {
        // todo 删除题目逻辑
        return false;
    }

    @Override
    public boolean updateProblem(UpdateProblemRequest params) {
        //todo 修改题目逻辑
        return false;
    }
}
