package com.closer.server.api;

import com.closer.server.support.common.BaseResponse;
import com.closer.server.support.common.ResultUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
public class testController {

    @GetMapping("/")
    public BaseResponse<String> healthCheck() {
        return ResultUtils.success("测试");
    }


}
