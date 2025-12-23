package com.gift.cloudpicturebackend.controller;

import com.gift.cloudpicturebackend.common.BaseResponse;
import com.gift.cloudpicturebackend.common.ResultUtils;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * - @Author: 先替宇宙收下
 * - @Date: 2025-10-24 19:55。
 * - @Description: 健康检查
 */


@RestController
@RequestMapping("/")
public class MainController {
    @GetMapping("/health")
    public BaseResponse<String> healthCheck(){
        return ResultUtils.success("ok");
    }
}
