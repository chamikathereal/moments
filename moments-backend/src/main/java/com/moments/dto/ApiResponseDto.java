package com.moments.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@Schema(description = "Standard success response")
public class ApiResponseDto {

    @Schema(description = "Response timestamp", example = "2026-04-02T18:45:00")
    private LocalDateTime timestamp;

    @Schema(description = "HTTP status code", example = "201")
    private int status;

    @Schema(description = "Success message", example = "User registered successfully")
    private String message;
}