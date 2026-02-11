package com.yizl.decisionapplication.exception;

import com.yizl.decisionapplication.common.ResultCode;

public class ApiException extends RuntimeException{
    private final ResultCode code;

    public ApiException(ResultCode code, String message){
        super(message);
        this.code = code;
    }

    public ResultCode getCode() {
        return code;
    }
}
