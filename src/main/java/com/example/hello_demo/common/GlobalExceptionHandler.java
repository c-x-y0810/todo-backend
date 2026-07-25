package com.example.hello_demo.common;

import com.example.hello_demo.common.Result;
import com.example.hello_demo.exception.BusinessException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
@RestControllerAdvice
public class GlobalExceptionHandler {

        //业务异常（登陆失败、越权、todo不存在等）
        @ExceptionHandler(BusinessException.class)
        public Result handleBusinessException(BusinessException e){
            return Result.fail(e.getCode(),e.getMessage());
        }
        //缺少请求参数
        @ExceptionHandler(MissingServletRequestParameterException.class)
        public Result handleMissingParam(MissingServletRequestParameterException e){
            return Result.fail(400,"缺少参数："+e.getParameterName());
        }
        //其他未知异常
        @ExceptionHandler(Exception.class)
        public Result handleException(Exception e){
            return Result.fail(500,"服务器错误"+e.getMessage());
        }
    }

