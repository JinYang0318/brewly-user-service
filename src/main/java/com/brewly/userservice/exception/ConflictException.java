package com.brewly.userservice.exception;

import com.brewly.userservice.constant.ErrorCode;
import lombok.Getter;

@Getter
public class ConflictException extends RuntimeException {

    private final String errorCode;

    public ConflictException(ErrorCode errorCode, Object... args) {
        super(errorCode.format(args));
        this.errorCode = errorCode.getCode();
    }
}
