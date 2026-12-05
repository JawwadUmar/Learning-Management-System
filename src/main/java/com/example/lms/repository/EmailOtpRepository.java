package com.example.lms.repository;

import com.example.lms.model.EmailOtpModel;
import jakarta.persistence.LockModeType;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface EmailOtpRepository extends JpaRepository<EmailOtpModel, UUID> {
  @Lock(LockModeType.PESSIMISTIC_WRITE)
  @Query("select otp from EmailOtpModel otp where otp.id = :id")
  Optional<EmailOtpModel> findByIdForUpdate(@Param("id") UUID id);
}
