package com.example.activityapi.common;

public class Result<T> {
    private Integer code;
    private String msg;
    private T data;

    public static <T> Result<T> ok(Integer code, String msg, T data) {
        Result<T> result = new Result<>();
        result.code = code;
        result.msg = msg;
        result.data = data;
        return result;
    }

    public static <T> Result<T> fail(Integer code, String msg) {
        return ok(code, msg, null);
    }

    public Integer getCode() { return code; }
    public String getMsg() { return msg; }
    public T getData() { return data; }
}
