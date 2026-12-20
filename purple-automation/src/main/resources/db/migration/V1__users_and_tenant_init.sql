CREATE SCHEMA IF NOT EXISTS tenant AUTHORIZATION CURRENT_USER;

CREATE TABLE IF NOT EXISTS tenant.tenants (
    id BIGINT PRIMARY KEY,
    organisation_name VARCHAR(255),
    email VARCHAR(255) NOT NULL,
    phone_number VARCHAR(255) NOT NULL
);

CREATE TABLE IF NOT EXISTS tenant.users (
    id BIGINT PRIMARY KEY,
    email VARCHAR(255) NOT NULL,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(40),
    tenant_id BIGINT NOT NULL,
    CONSTRAINT fk_users_tenant
        FOREIGN KEY (tenant_id)
        REFERENCES tenant.tenants (id)
);