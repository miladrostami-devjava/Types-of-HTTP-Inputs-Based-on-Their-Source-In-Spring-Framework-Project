package com.orgazination.wrapper;

import java.util.List;

public record ApiResponse<T>(boolean success, T data, List<String> errors) {

    public static <T> ApiResponse<T> success(T data){
        return new ApiResponse<>(true, data, List.of());
    }

    public static <T> ApiResponse<T> failure(List<String> errors){
        return new ApiResponse<>(false, null, errors);
    }
}