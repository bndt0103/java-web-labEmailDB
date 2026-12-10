-- PostgreSQL script for Chapter 12 Email List (pgAdmin 4)
-- 1. Create database named: murach
-- 2. Open Query Tool on database "murach" and run this script

DROP TABLE IF EXISTS users;

CREATE TABLE users (
    userid SERIAL PRIMARY KEY,
    email VARCHAR(100) NOT NULL UNIQUE,
    firstname VARCHAR(50) NOT NULL,
    lastname VARCHAR(50) NOT NULL
);

INSERT INTO users (email, firstname, lastname) VALUES
    ('jsmith@gmail.com', 'John', 'Smith'),
    ('andi@murach.com', 'Andrea', 'Steelman'),
    ('joelmurach@yahoo.com', 'Joel', 'Murach');

-- Verify data
SELECT * FROM users ORDER BY userid;
