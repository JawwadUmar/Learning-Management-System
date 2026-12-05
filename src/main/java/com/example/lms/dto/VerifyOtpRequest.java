package com.example.lms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import java.util.UUID;
import lombok.Data;
import lombok.ToString;

@Data
public class VerifyOtpRequest {
  @NotNull(message = "OTP ID is required")
  private UUID otpId;

  @ToString.Exclude
  @NotBlank(message = "OTP is required")
  @Pattern(regexp = "\\d{6}", message = "OTP must be exactly 6 digits")
  private String otp;
}
