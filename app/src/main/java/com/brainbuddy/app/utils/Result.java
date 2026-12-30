package com.brainbuddy.app.utils;

public final class Result<T> {
    private final T data;
    private final String error;
    private final boolean loading;

    private Result(T data, String error, boolean loading) {
        this.data = data; this.error = error; this.loading = loading;
    }
    public static <T> Result<T> success(T data) { return new Result<>(data, null, false); }
    public static <T> Result<T> error(String error) { return new Result<>(null, error, false); }
    public static <T> Result<T> loading() { return new Result<>(null, null, true); }
    public T getData() { return data; }
    public String getError() { return error; }
    public boolean isLoading() { return loading; }
    public boolean isSuccess() { return data != null && error == null; }
}
