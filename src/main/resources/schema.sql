-- 员工表
CREATE TABLE IF NOT EXISTS employee (
                                        id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                        name VARCHAR(50) NOT NULL,
    age INT NOT NULL,
    position VARCHAR(100)
    );

-- 操作日志表
CREATE TABLE IF NOT EXISTS operation_log (
                                             id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                             action VARCHAR(50) NOT NULL,
    emp_id BIGINT,
    operate_time TIMESTAMP DEFAULT CURRENT_TIMESTAMP
    );