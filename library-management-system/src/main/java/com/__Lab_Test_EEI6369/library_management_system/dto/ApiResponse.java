package com.__Lab_Test_EEI6369.library_management_system.dto;

public record ApiResponse<T>(
        int status,
        String message,
        T data
) {
}

