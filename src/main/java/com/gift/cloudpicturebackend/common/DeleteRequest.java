package com.gift.cloudpicturebackend.common;

import lombok.Data;

import java.io.Serializable;

/**
 * - @Author: 先替宇宙收下
 * - @Date: 2025-10-24 19:44。
 * - @Description: 通用删除请求类
 */

@Data
public class DeleteRequest implements Serializable {
    /**
     * id
     */
    private Long id;

    private static final long serialVersionUID = 1L;
}
