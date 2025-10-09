package com.closer.server.biz.problem.service;

import com.closer.server.biz.problem.dto.SubmissionSearchRequest;
import com.closer.server.biz.problem.dto.vo.SubmissionVO;
import com.mybatisflex.core.paginate.Page;
import com.mybatisflex.core.service.IService;
import com.closer.server.biz.problem.entity.Submission;

/**
 * 提交记录表 服务层。
 *
 * @author closer
 */
public interface SubmissionService extends IService<Submission> {

    /**
     * 提交列表
     * @param params 查询参数
     * @return 提交列表
     */
    Page<SubmissionVO> search(SubmissionSearchRequest params);
}
