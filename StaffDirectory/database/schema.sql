-- Optional. The application creates the database and table itself on first start.
CREATE DATABASE IF NOT EXISTS employee_portal CHARACTER SET utf8mb4;
USE employee_portal;

CREATE TABLE IF NOT EXISTS employees (
    id            BIGINT       NOT NULL AUTO_INCREMENT PRIMARY KEY,
    name          VARCHAR(60)  NOT NULL,
    date_of_birth DATE         NOT NULL,
    gender        VARCHAR(10)  NOT NULL,
    address       VARCHAR(200) NOT NULL,
    city          VARCHAR(60)  NOT NULL,
    state         VARCHAR(60)  NOT NULL,
    login_id      VARCHAR(30)  NOT NULL UNIQUE,
    password_hash VARCHAR(200) NOT NULL,
    created_at    DATETIME     NOT NULL
) ENGINE=InnoDB;
