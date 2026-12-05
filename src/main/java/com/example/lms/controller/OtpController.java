package com.example.lms.controller;

import com.example.lms.dto.response.ApiResponse;
import com.example.lms.dto.GeneratedOtp;
import com.example.lms.dto.request.OtpRequest;
import com.example.lms.dto.response.OtpResponse;
import com.example.lms.dto.request.VerifyOtpRequest;
import com.example.lms.service.OtpService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth/otp")
@RequiredArgsConstructor
public class OtpController {
  private final OtpService otpService;

  @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
  public ResponseEntity<ApiResponse<OtpResponse>> createOtp(
      @Valid @RequestBody OtpRequest request) {
    GeneratedOtp generatedOtp = otpService.createOtp(request);
    OtpResponse response =
        new OtpResponse(generatedOtp.getOtpId(), generatedOtp.getExpiresAt());
    return ResponseEntity.status(HttpStatus.CREATED)
        .body(new ApiResponse<>(true, "OTP created", response));
  }

  @PostMapping(value = "/verify", consumes = MediaType.APPLICATION_JSON_VALUE)
  public ResponseEntity<ApiResponse<Void>> verifyOtp(
      @Valid @RequestBody VerifyOtpRequest request) {
    otpService.verifyOtp(request);
    return ResponseEntity.ok(new ApiResponse<>(true, "OTP verified successfully", null));
  }
}
