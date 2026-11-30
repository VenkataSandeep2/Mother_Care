USE mothercare_db;

show tables;


select * from users;

describe users;

drop  table users;


CREATE TABLE users (
    user_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    full_name VARCHAR(100) NOT NULL,
    email VARCHAR(150) UNIQUE,
    mobile_number VARCHAR(15) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    age INT NULL,
    gender VARCHAR(20) NULL,
    role VARCHAR(20) NOT NULL DEFAULT 'USER',
    status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',
    email_verified BOOLEAN NOT NULL DEFAULT FALSE,
    mobile_verified BOOLEAN NOT NULL DEFAULT FALSE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP
);

SELECT user, host
FROM mysql.user
WHERE user = 'root';

ALTER USER 'mothercare_app'@'localhost'
IDENTIFIED BY 'MotherCare@12345';

USE mothercare_db;


DESCRIBE users;
SELECT COUNT(*) AS total_users
FROM users;

