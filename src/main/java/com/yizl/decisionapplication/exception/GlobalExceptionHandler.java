package com.yizl.decisionapplication.exception;

import com.yizl.decisionapplication.common.Result;
import com.yizl.decisionapplication.common.ResultCode;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private HttpStatus mapToStatus(ResultCode code){
        if (code == ResultCode.PARAM_ERROR) return HttpStatus.BAD_REQUEST;
        if (code == ResultCode.UNAUTHORIZED) return HttpStatus.UNAUTHORIZED;
        return HttpStatus.INTERNAL_SERVER_ERROR;
    }

    @ExceptionHandler(ApiException.class)
    public ResponseEntity<Result<?>> handleApiException(ApiException exception){
        ResultCode code = exception.getCode();
        HttpStatus status = mapToStatus(code);
        return ResponseEntity.status(status).body(Result.fail(code));
    }
}
