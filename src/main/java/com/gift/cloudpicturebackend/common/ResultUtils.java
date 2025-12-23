package com.gift.cloudpicturebackend.common;

import com.gift.cloudpicturebackend.exception.ErrorCode;

/**
 * - @Author: 先替宇宙收下
 * - @Date: 2025-10-20 19:04。
 * - @description: 响应结果工具类
 */

public class ResultUtils {

    /**
     * 成功
     * @param data  数据
     * @param <T>   数据类型
     * @return 响应
     */
    public static <T> BaseResponse<T> success(T data){
        return new BaseResponse<>(0, data, "ok");
    }

    /**
     * 失败
     * @param errorCode     错误码
     * @return              响应
     */
    public static BaseResponse<?> error(ErrorCode errorCode){
        return new BaseResponse<>(errorCode);
    }

    /**
     * 失败
     * @param errorCode     错误码
     * @param message       错误信息
     * @return              响应
     */
    public static BaseResponse<?> error(int errorCode , String message){
        return new BaseResponse<>(errorCode, null, message);
    }

    /**
     * 失败
     * @param errorCode     错误码
     * @return              响应
     */
    public static BaseResponse<?> error(ErrorCode errorCode , String message){
        return new BaseResponse<>(errorCode.getCode(), null, message);
    }
}
