package com.example.lms.dto.request;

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
  @Pattern(regexp = "[0-9]{4,10}", message = "OTP must contain 4 to 10 digits")
  private String otp;
}
