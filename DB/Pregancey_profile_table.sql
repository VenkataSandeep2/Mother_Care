
CREATE TABLE pregnancy_profiles (

    pregnancy_id BIGINT AUTO_INCREMENT PRIMARY KEY,

    user_id BIGINT NOT NULL,

    lmp_date DATE NULL,

    expected_due_date DATE NULL,

    due_date_source VARCHAR(20) NOT NULL DEFAULT 'LMP',

    pregnancy_status VARCHAR(20) NOT NULL DEFAULT 'ACTIVE',

    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,

    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
        ON UPDATE CURRENT_TIMESTAMP,

    CONSTRAINT fk_pregnancy_user
        FOREIGN KEY (user_id)
        REFERENCES users(user_id),

    INDEX idx_pregnancy_user (user_id),

    INDEX idx_pregnancy_status (pregnancy_status)

);


DESCRIBE pregnancy_profiles;

SELECT * FROM pregnancy_profiles;

