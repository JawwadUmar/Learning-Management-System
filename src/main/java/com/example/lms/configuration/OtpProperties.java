package com.example.lms.configuration;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import java.time.Duration;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.time.DurationMin;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;
import org.springframework.validation.annotation.Validated;

@Getter
@Setter
@Component
@Validated
@ConfigurationProperties(prefix = "otp")
public class OtpProperties {
  @NotNull
  @DurationMin(seconds = 1)
  private Duration lifetime;

  @Min(1)
  private int maxAttempts;

  @Min(4)
  @Max(10)
  private int length;
}
