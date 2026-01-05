-- Create tables for SSO demo
CREATE TABLE IF NOT EXISTS app_user (
    id SERIAL PRIMARY KEY,
    username VARCHAR(100) UNIQUE NOT NULL,
    password_hash VARCHAR(255) NOT NULL,
    display_name VARCHAR(255),
    enabled BOOLEAN DEFAULT TRUE,
    created_at TIMESTAMPTZ DEFAULT NOW()
);

CREATE TABLE IF NOT EXISTS audit_event (
    id SERIAL PRIMARY KEY,
    username VARCHAR(100),
    event_type VARCHAR(50),
    source VARCHAR(50),
    event_time TIMESTAMPTZ DEFAULT NOW(),
    details TEXT
);

CREATE TABLE IF NOT EXISTS sso_token (
    token VARCHAR(100) PRIMARY KEY,
    user_id INTEGER REFERENCES app_user(id) ON DELETE CASCADE,
    issued_at TIMESTAMPTZ DEFAULT NOW(),
    expires_at TIMESTAMPTZ
);

INSERT INTO app_user (username, password_hash, display_name)
VALUES ('alice', '$2a$10$CzE/bpDdaxnUwbVPSjpr2uqSeJkYxwojQWnCHT.0n4mI1m4H6dQre', 'Alice Example')
ON CONFLICT (username) DO NOTHING;
