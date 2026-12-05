package com.example.lms.dto;

import java.time.Instant;
import java.util.UUID;
import lombok.Value;

@Value
public class OtpResponse {
  UUID otpId;
  Instant expiresAt;
}
