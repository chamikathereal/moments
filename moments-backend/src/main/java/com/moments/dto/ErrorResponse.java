package com.moments.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@Schema(description = "Standard error response")
public class ErrorResponse {

    @Schema(description = "Error timestamp", example = "2026-04-02T18:50:00")
    private LocalDateTime timestamp;

    @Schema(description = "HTTP status code", example = "400")
    private int status;

    @Schema(description = "Error summary", example = "Validation failed")
    private String message;

    @Schema(
            description = "List of detailed errors",
            example = "[\"email: Invalid email format\", \"password: Password must be at least 6 characters\"]"
    )
    private List<String> errors;
}