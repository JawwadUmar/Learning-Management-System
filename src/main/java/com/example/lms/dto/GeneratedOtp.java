package com.example.lms.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import java.time.Instant;
import java.util.UUID;
import lombok.ToString;
import lombok.Value;

/** Internal result containing the code for a future email delivery service. */
@Value
public class GeneratedOtp {
  UUID otpId;
  Instant expiresAt;

  @JsonIgnore
  @ToString.Exclude
  String otp;
}
