package com.closer.server.mapper.problem;

import com.mybatisflex.core.BaseMapper;
import com.closer.server.biz.problem.entity.TestCase;
import com.mybatisflex.core.query.QueryWrapper;

/**
 * 测试样例表 映射层。
 *
 * @author closer
 */
public interface TestCaseMapper extends BaseMapper<TestCase> {

    default long getByProblemId(Long problemId) {
        var queryWrapper = new QueryWrapper().eq("problem_id", problemId);
        return selectOneByQuery(queryWrapper).getId();
    }

}
