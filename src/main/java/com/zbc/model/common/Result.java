package com.zbc.model.common;

import com.zbc.enums.ErrorCodeEnum;
import lombok.Data;

import java.io.Serializable;

/**
 * 统一响应结果
 *
 * @author zbc
 */
@Data
public class Result<T> implements Serializable {

    /**
     * 响应码
     */
    private Integer code;

    /**
     * 描述信息
     */
    private String message;

    /**
     * 响应数据
     */
    private T data;

    public Result(Integer code, String message, T data) {
        this.code = code;
        this.message = message;
        this.data = data;
    }

    public Result(int code, T data) {
        this(code, "", data);
    }

    public Result(ErrorCodeEnum errorCode) {
        this(errorCode.getCode(), errorCode.getMessage(), null);
    }

    public static <T> Result<T> success() {
        return new Result<>(0, "OK", null);
    }

    public static <T> Result<T> success(T data) {
        return new Result<>(0, "OK", data);
    }

    public static <T> Result<T> error(int code, String message) {
        return new Result<>(code, message, null);
    }

    public static Result<?> error(ErrorCodeEnum errorCode) {
        return new Result<>(errorCode);
    }

    public static Result<?> error(ErrorCodeEnum errorCode, String message) {
        return new Result<>(errorCode.getCode(), message, null);
    }
}