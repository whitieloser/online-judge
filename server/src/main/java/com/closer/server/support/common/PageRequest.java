package com.closer.server.support.common;

import lombok.Data;

/**
 * 分页请求
 *
 * @author closer
 */
@Data
public class PageRequest {

    /**
     * 当前页号
     */
    private int pageNumber = 1;

    /**
     * 页面大小
     */
    private int pageSize = 10;

}
