package com.closer.server.api.admin;

import com.closer.server.biz.problem.dto.AddProblemRequest;
import com.closer.server.biz.problem.dto.UpdateProblemRequest;
import com.closer.server.biz.problem.service.ProblemService;
import com.closer.server.support.common.BaseResponse;
import com.closer.server.support.common.ResultUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 题目表 控制层。
 *
 * @author closer
 */
@RestController
@RequestMapping("/admin/problem")
public class AdminProblemController {

    private final ProblemService problemService;

    public AdminProblemController(ProblemService problemService) {
        this.problemService = problemService;
    }

    @PostMapping("/add")
    public BaseResponse<Long> add(@RequestBody AddProblemRequest params) {
        var questionId = problemService.add(params);
        return ResultUtils.success(questionId);
    }

    @PostMapping("/update")
    public BaseResponse<Boolean> update(@RequestBody UpdateProblemRequest params) {
        var result = problemService.updateProblem(params);
        return ResultUtils.success(result);
    }

    @PostMapping("/delete")
    public BaseResponse<Boolean> delete(Long id) {
        var result = problemService.delete(id);
        return ResultUtils.success(result);
    }

}
