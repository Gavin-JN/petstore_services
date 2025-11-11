package com.csu.account_service.util;


import com.csu.account_service.common.CommonResponse;
import com.csu.account_service.entity.InvalidTokenException;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.MissingServletRequestParameterException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.method.annotation.HandlerMethodValidationException;

import java.security.SignatureException;
import java.util.List;
import java.util.stream.Collectors;

@ControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    Logger logger= LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(MissingServletRequestParameterException.class)
    @ResponseStatus(code= HttpStatus.BAD_REQUEST)
    @ResponseBody
    public CommonResponse<Object> handleMissingServletRequestParameterException(MissingServletRequestParameterException e) {
//        e.printStackTrace();
        logger.error(e.getMessage());
        return CommonResponse.createForError("缺少参数");
    }


    @ExceptionHandler(InvalidTokenException.class)
    @ResponseStatus(code= HttpStatus.BAD_REQUEST)
    @ResponseBody
    public CommonResponse<Object> handleInvalidTokenException(InvalidTokenException e) {
        logger.error(e.getMessage());
        return CommonResponse.createForError("token 无效");
    }


    @ExceptionHandler(NullPointerException.class)
    @ResponseStatus(code= HttpStatus.BAD_REQUEST)
    @ResponseBody
    public CommonResponse<Object> handleNullPointerException(NullPointerException e) {
        logger.error(e.getMessage());
        return CommonResponse.createForError("参数错误");
    }


    @ExceptionHandler(ConstraintViolationException.class)
    @ResponseStatus(code= HttpStatus.INTERNAL_SERVER_ERROR)
    @ResponseBody
    public CommonResponse<Object> handleConstraintViolationException(ConstraintViolationException e) {
        logger.error(e.getMessage());
        return CommonResponse.createForError(e.getMessage());
    }


    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(code= HttpStatus.BAD_REQUEST)
    @ResponseBody
    public CommonResponse<Object> handleMethodArgumentNotValidException(MethodArgumentNotValidException e) {
        logger.error(e.getMessage());
        List<String> errorMessages = e.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(fieldError -> fieldError.getDefaultMessage()) // 获取默认错误信息
                .collect(Collectors.toList());
        return CommonResponse.createForError(errorMessages.get(0));
    }


    @ExceptionHandler(HandlerMethodValidationException.class)
    @ResponseStatus(code = HttpStatus.BAD_REQUEST)
    @ResponseBody
    public CommonResponse<Object> handleHandlerMethodValidationException(HandlerMethodValidationException e) {

        List<String> errorMessages = e.getAllErrors().stream()
                .map(error -> error.getDefaultMessage()) // 获取 @NotBlank(message = "...") 里的 message
                .collect(Collectors.toList());

        String errorMessage = String.join(", ", errorMessages); // 合并多个错误信息

        logger.error(e.getMessage());
        return CommonResponse.createForError(errorMessage);
    }


    @ExceptionHandler(HttpMessageNotReadableException.class)
    @ResponseStatus(code= HttpStatus.BAD_REQUEST)
    @ResponseBody
    public CommonResponse<Object> handleHttpMessageNotReadableException(HttpMessageNotReadableException e) {
        logger.error(e.getMessage());
        return CommonResponse.createForError("缺少参数");
    }

    @ExceptionHandler(SignatureException.class)
    @ResponseStatus(code= HttpStatus.BAD_REQUEST)
    @ResponseBody
    public CommonResponse<Object> handleSignatureException(SignatureException e) {
        logger.error(e.getMessage());
        return CommonResponse.createForError("token 错误");
    }



    @ExceptionHandler(Exception.class)
    @ResponseStatus(code= HttpStatus.INTERNAL_SERVER_ERROR)
    @ResponseBody
    public CommonResponse<Object> handleException(Exception e) {
        logger.error(e.getMessage());
        e.printStackTrace();
        return CommonResponse.createForError("服务器异常");
    }
}
