package com.example.hello_demo.common;

public class Result {
    private int code;
    private  String message;
    private Object data;
    public static Result ok(Object data){
        Result r = new Result();
        r.code = 200;
        r.message = "success";
        r.data = data;
        return r;
    }
    public static Result fail(int code,String message){
        Result r = new Result();
        r.code = code;
        r.message = message;
        return r;
    }

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }

    public Object getData() {
        return data;
    }
}
