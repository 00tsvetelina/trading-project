CREATE TABLE users (
                       id BIGINT AUTO_INCREMENT PRIMARY KEY,
                       name VARCHAR(255) NOT NULL
);

CREATE TABLE accounts (
                          id BIGINT AUTO_INCREMENT PRIMARY KEY,
                          user_id BIGINT NOT NULL,
                          balance DECIMAL(12,2) NOT NULL,
                          FOREIGN KEY (user_id) REFERENCES users(id)
);

CREATE TABLE transactions (
                              id BIGINT AUTO_INCREMENT PRIMARY KEY,
                              account_id BIGINT NOT NULL,
                              amount DECIMAL(12,2) NOT NULL,
                              created_at TIMESTAMP NOT NULL,
                              FOREIGN KEY (account_id) REFERENCES accounts(id)
);