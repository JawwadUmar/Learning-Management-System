package com.example.lms.dto.request;

import com.example.lms.enums.OtpPurpose;
import com.example.lms.model.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class OtpRequest {
  @NotBlank(message = "Email is required")
  @Email(message = "Invalid email format")
  @Size(max = 254, message = "Email must not exceed 254 characters")
  private String email;

  @NotNull(message = "OTP purpose is required")
  private OtpPurpose purpose;

  @NotNull(message = "Role is required")
  private Role role;
}
