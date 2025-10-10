package com.closer.server.biz.problem.service.impl;

import com.mybatisflex.spring.service.impl.ServiceImpl;
import com.closer.server.biz.problem.entity.TestCase;
import com.closer.server.mapper.problem.TestCaseMapper;
import com.closer.server.biz.problem.service.TestCaseService;
import org.springframework.stereotype.Service;

/**
 * 测试样例表 服务层实现。
 *
 * @author closer
 */
@Service
public class TestCaseServiceImpl extends ServiceImpl<TestCaseMapper, TestCase>  implements TestCaseService{

}
