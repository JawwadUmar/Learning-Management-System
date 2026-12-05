package com.example.lms.service;

import com.example.lms.configuration.OtpProperties;
import com.example.lms.dto.GeneratedOtp;
import com.example.lms.dto.request.OtpRequest;
import com.example.lms.dto.request.VerifyOtpRequest;
import com.example.lms.exception.InvalidRequestException;
import com.example.lms.model.EmailOtpModel;
import com.example.lms.repository.EmailOtpRepository;
import java.security.SecureRandom;
import java.time.Instant;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class OtpService {
  private final EmailOtpRepository emailOtpRepository;
  private final PasswordEncoder passwordEncoder;
  private final OtpProperties otpProperties;
  private final SecureRandom secureRandom = new SecureRandom();

  @Transactional
  public GeneratedOtp createOtp(OtpRequest request) {
    String otp = generateOTP();
    EmailOtpModel savedOtp = saveOtpHash(request, otp);
    return new GeneratedOtp(savedOtp.getId(), savedOtp.getExpiresAt(), otp);
  }

  private String generateOTP() {
    StringBuilder otp = new StringBuilder(otpProperties.getLength());
    for (int i = 0; i < otpProperties.getLength(); i++) {
      otp.append(secureRandom.nextInt(10));
    }
    return otp.toString();
  }

  private EmailOtpModel saveOtpHash(OtpRequest request, String otp) {
    Instant now = Instant.now();
    return emailOtpRepository.save(
        EmailOtpModel.builder()
            .email(request.getEmail())
            .role(request.getRole())
            .purpose(request.getPurpose())
            .otpHash(passwordEncoder.encode(otp))
            .createdAt(now)
            .expiresAt(now.plus(otpProperties.getLifetime()))
            .build());
  }

  // A wrong code must commit the incremented attempt count before returning an error.
  @Transactional(noRollbackFor = InvalidRequestException.class)
  public void verifyOtp(VerifyOtpRequest request) {
    if (request.getOtp() == null || request.getOtp().length() != otpProperties.getLength()) {
      throw new InvalidRequestException(
          "OTP must be exactly " + otpProperties.getLength() + " digits");
    }

    EmailOtpModel otp =
        emailOtpRepository
            .findByIdForUpdate(request.getOtpId())
            .orElseThrow(() -> new InvalidRequestException("Invalid OTP"));

    if (otp.getConsumedAt() != null) {
      throw new InvalidRequestException("OTP has already been used");
    }
    if (isOTPExpired(otp)) {
      throw new InvalidRequestException("OTP has expired");
    }
    if (isMaxAttemptLimitReached(otp)) {
      throw new InvalidRequestException("OTP attempt limit reached; request a new OTP");
    }

    otp.setAttemptCount(otp.getAttemptCount() + 1);
    if (!passwordEncoder.matches(request.getOtp(), otp.getOtpHash())) {
      throw new InvalidRequestException("Invalid OTP");
    }

    // Check again in case password hashing crossed the expiry boundary.
    Instant verifiedAt = Instant.now();
    if (!otp.getExpiresAt().isAfter(verifiedAt)) {
      throw new InvalidRequestException("OTP has expired");
    }
    otp.setConsumedAt(verifiedAt);
  }

  private boolean isOTPExpired(EmailOtpModel otp) {
    return !otp.getExpiresAt().isAfter(Instant.now());
  }

  private boolean isMaxAttemptLimitReached(EmailOtpModel otp) {
    return otp.getAttemptCount() >= otpProperties.getMaxAttempts();
  }
}
