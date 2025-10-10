package com.closer.server.biz.problem.dto;


import lombok.Data;

import java.io.Serial;
import java.io.Serializable;

@Data
public class SubmitRequest implements Serializable {
    @Serial
    private static final long serialVersionUID = 8621167356382438713L;

    private Long problemId;

    private String code;

    private String language;
}
