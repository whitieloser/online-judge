package com.closer.server.mapper.problem;

import com.mybatisflex.core.BaseMapper;
import com.closer.server.biz.problem.entity.Submission;
import com.mybatisflex.core.update.UpdateChain;

/**
 * 提交记录表 映射层。
 *
 * @author closer
 */
public interface SubmissionMapper extends BaseMapper<Submission> {


    /**
     * 更新提交状态
     * @param id 提交记录ID
     * @param state 状态
     * @return 更新结果
     */
    default boolean updateState(Long id, String state){
        return UpdateChain.of(Submission.class)
                .set(Submission::getStatus, state)
                .where(Submission::getId).eq(id)
                .update();
    }

    default boolean updateJudgeInfo(Long questionSubmitId, String JudgeInfo){
        return UpdateChain.of(Submission.class)
                .set(Submission::getJudgeInfo, JudgeInfo)
                .where(Submission::getId).eq(questionSubmitId)
                .update();
    }
}
