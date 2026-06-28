CREATE TABLE IF NOT EXISTS promotion_requests (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    surname VARCHAR(100) NOT NULL,
    cv_uuid UUID NOT NULL,
    position_id BIGINT NOT NULL,
    budget DECIMAL(10, 2) NOT NULL,
    status VARCHAR(50) NOT NULL,
    external_accounting_id BIGINT,
    external_security_id BIGINT
);