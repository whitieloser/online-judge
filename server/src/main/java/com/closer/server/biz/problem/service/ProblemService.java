package com.closer.server.biz.problem.service;

import com.closer.server.biz.problem.dto.AddProblemRequest;
import com.closer.server.biz.problem.dto.UpdateProblemRequest;
import com.mybatisflex.core.service.IService;
import com.closer.server.biz.problem.entity.Problem;

/**
 * 题目表 服务层。
 *
 * @author closer
 */
public interface ProblemService extends IService<Problem> {

    long add(AddProblemRequest params);

    boolean delete(Long id);

    boolean updateProblem(UpdateProblemRequest params);
}
