package com.evservicecenter.mobile.domain.entities;

/**
 * Generic API response wrapper
 * Clean Architecture - Domain Layer
 */
public class ApiResponse<T> {
    private boolean success;
    private String message;
    private T data;
    private String[] errors;

    public ApiResponse() {}

    public ApiResponse(boolean success, String message, T data, String[] errors) {
        this.success = success;
        this.message = message;
        this.data = data;
        this.errors = errors;
    }

    // Getters and Setters
    public boolean isSuccess() { return success; }
    public void setSuccess(boolean success) { this.success = success; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public T getData() { return data; }
    public void setData(T data) { this.data = data; }

    public String[] getErrors() { return errors; }
    public void setErrors(String[] errors) { this.errors = errors; }
}
