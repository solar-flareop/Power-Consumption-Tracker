CREATE TABLE "users" (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    surname VARCHAR(100),
    email VARCHAR(255) NOT NULL,
    address TEXT,
    alerting_enabled BOOLEAN NOT NULL DEFAULT false,
    energy_alerting_threshold DOUBLE PRECISION NOT NULL DEFAULT 0,
    CONSTRAINT uk_user_email UNIQUE (email)
);