CREATE TABLE email_otp_model (
    id UUID PRIMARY KEY,
    otp_hash VARCHAR(255) NOT NULL,
    purpose VARCHAR(255) NOT NULL,
    expires_at TIMESTAMP(6) WITH TIME ZONE NOT NULL,
    created_at TIMESTAMP(6) WITH TIME ZONE NOT NULL,
    consumed_at TIMESTAMP(6) WITH TIME ZONE,
    attempt_count INTEGER NOT NULL DEFAULT 0,
    version BIGINT NOT NULL DEFAULT 0,
    email VARCHAR(254) NOT NULL,
    role VARCHAR(255) NOT NULL,
    CONSTRAINT chk_email_otp_attempt_count CHECK (attempt_count >= 0),
    CONSTRAINT chk_email_otp_expiry CHECK (expires_at > created_at)
);

CREATE INDEX idx_email_otp_recipient ON email_otp_model (email, role, purpose);
CREATE INDEX idx_email_otp_expires_at ON email_otp_model (expires_at);
