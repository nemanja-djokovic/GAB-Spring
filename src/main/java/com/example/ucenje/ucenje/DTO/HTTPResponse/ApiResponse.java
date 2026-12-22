package com.example.ucenje.ucenje.DTO.HTTPResponse;

public class ApiResponse<T>{
    private boolean success;
    private String message;
    private T data;

    public ApiResponse(boolean success, String message, T data){
        this.success = success;
        this.message = message;
        this.data = data;
    }

    public static  <T> ApiResponse<T> ok(T data){
        return  new ApiResponse<T>(true, "success", data);
    }

    public static <T> ApiResponse<T> bad(T data){
        return new ApiResponse<T>(false, "no success", data);
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }
}
