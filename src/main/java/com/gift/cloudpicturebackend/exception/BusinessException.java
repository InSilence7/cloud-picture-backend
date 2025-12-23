package com.gift.cloudpicturebackend.exception;

import lombok.Getter;

/**
 * - @Author: 先替宇宙收下
 * - @Date: 2025-10-24 19:20。
 * - @description: 自定义异常类
 */

@Getter
public class BusinessException extends RuntimeException{
    /*
        错误码
     */
    private final int code;

    public BusinessException(int code, String message) {
        super(message);
        this.code = code;
    }

    public BusinessException(ErrorCode errorCode){
        super(errorCode.getMessage());
        this.code = errorCode.getCode();
    }

    public BusinessException(ErrorCode errorCode, String message){
        super(message);
        this.code = errorCode.getCode();
    }
}
