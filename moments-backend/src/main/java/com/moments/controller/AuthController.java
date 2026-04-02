package com.moments.controller;

import com.moments.dto.ApiResponseDto;
import com.moments.dto.ErrorResponse;
import com.moments.dto.RegisterRequest;
import com.moments.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

 import com.moments.dto.VerifyOtpRequest;
 import io.swagger.v3.oas.annotations.Operation;
 import io.swagger.v3.oas.annotations.responses.ApiResponse;
 import io.swagger.v3.oas.annotations.responses.ApiResponses;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor

// NEW: Group this controller in Swagger
@Tag(name = "Authentication", description = "User registration and authentication APIs")
public class AuthController {

    private final UserService userService;

    // NEW: Add detailed API documentation
    @Operation(
            summary = "Register a new user",
            description = "Creates a new user account using email and password"
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "User registered successfully",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ApiResponseDto.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Validation failed",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "409",
                    description = "Email already registered",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponse.class)
                    )
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Unexpected server error",
                    content = @Content(
                            mediaType = "application/json",
                            schema = @Schema(implementation = ErrorResponse.class)
                    )
            )
    })
    @PostMapping("/register")
    // NEW: @Valid triggers validation from DTO
    public ResponseEntity<ApiResponseDto> register(@Valid @RequestBody RegisterRequest request) {
        userService.register(request);

        ApiResponseDto response = new ApiResponseDto(
                LocalDateTime.now(),
                HttpStatus.CREATED.value(),
                "User registered successfully"
        );
        //  NEW: Use ResponseEntity instead of raw string
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @Operation(
            summary = "Verify email with OTP",
            description = "Verifies the user's email using the 6-digit code sent during registration."
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Email verified successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid or expired OTP")
    })
    @PostMapping("/verify-otp")
    public ResponseEntity<ApiResponseDto> verifyOtp(@Valid @RequestBody VerifyOtpRequest request) {
        userService.verifyUser(request);
        ApiResponseDto response = new ApiResponseDto(
                LocalDateTime.now(),
                HttpStatus.OK.value(),
                "Email verified successfully. You can now log in."
        );
        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}