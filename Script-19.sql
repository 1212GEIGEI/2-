CREATE DATABASE IF NOT EXISTS campus;
USE campus;

CREATE TABLE IF NOT EXISTS tasks (
    id INT PRIMARY KEY AUTO_INCREMENT,
    task_type VARCHAR(20) NOT NULL,    -- seeker / provider
    school VARCHAR(100) NOT NULL,
    task_date VARCHAR(50),
    start_time VARCHAR(50),
    class_period VARCHAR(50),
    my_gender VARCHAR(10),
    required_gender VARCHAR(10),
    subject VARCHAR(255),
    reward VARCHAR(50),
    contact VARCHAR(100) NOT NULL,
    status VARCHAR(20) DEFAULT 'waiting',  -- waiting / matched / expired
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
