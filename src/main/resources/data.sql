INSERT INTO addresses (
    -- id,
    street,
    city,
    country,
    zipcode,
    state)
VALUES (
    --1,
    'Teststraße 1',
    'München',
    'DE',
    '80331',
    'BY');

INSERT INTO user_table (
    --id,
    first_name,
    last_name,
    email,
    phone,
    role,
    address_id,
    created_at,
    updated_at
) VALUES (

    --1,
     'Max',
     'Mustermann',
     'max@test.com',
     '123456',
     'CUSTOMER',
     1,
     CURRENT_TIMESTAMP,
     CURRENT_TIMESTAMP
);
