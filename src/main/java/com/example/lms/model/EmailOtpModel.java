package com.example.lms.model;

import jakarta.persistence.*;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@EqualsAndHashCode(callSuper = true)
@Entity
@NoArgsConstructor
@SuperBuilder
@Getter
@Setter
@Table(name = "email_otp_model", indexes = {
    @Index(name = "idx_email_otp_recipient", columnList = "email, role, purpose"),
    @Index(name = "idx_email_otp_expires_at", columnList = "expires_at")
})
public class EmailOtpModel extends OtpModel{

    @Column(nullable = false, length = 254)
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;
}
