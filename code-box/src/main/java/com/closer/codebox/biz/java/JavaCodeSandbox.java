package com.closer.codebox.biz.java;


import com.closer.codebox.biz.CommonTemplate;
import com.closer.codebox.support.dto.ExecuteCodeRequest;
import com.closer.codebox.support.dto.JudgeInfo;
import org.springframework.stereotype.Component;

@Component
public class JavaCodeSandbox extends CommonTemplate {


    public JudgeInfo executeCode(ExecuteCodeRequest  params) {

        //todo 执行代码逻辑
        return JudgeInfo.builder()
                .message("Java代码测试")
                .memory(null)
                .time(null)
                .build();
     }
}
