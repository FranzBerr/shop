DROP TABLE IF EXISTS user_table;
DROP TABLE IF EXISTS addresses;

CREATE TABLE addresses (
                           id BIGINT AUTO_INCREMENT PRIMARY KEY,
                           street VARCHAR(40),
                           city VARCHAR(40),
                           state VARCHAR(40),
                           country VARCHAR(40),
                           zipcode VARCHAR(10)

);

CREATE TABLE user_table (
                            id BIGINT AUTO_INCREMENT PRIMARY KEY,
                            first_name VARCHAR(30),
                            last_name VARCHAR(30),
                            email VARCHAR(30), --UNIQUE,
                            phone VARCHAR(30), --UNIQUE,
                            role VARCHAR(30), --NOT NULL DEFAULT 'CUSTOMER
                            address_id BIGINT,
                            created_at TIMESTAMP,
                            updated_at TIMESTAMP,
                            CONSTRAINT fk_user_address
                                FOREIGN KEY (address_id)
                                    REFERENCES addresses(id)
                                    ON DELETE CASCADE
);
