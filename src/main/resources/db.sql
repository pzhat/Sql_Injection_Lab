DROP DATABASE IF EXISTS sqli_lab;
CREATE DATABASE sqli_lab;
USE sqli_lab;

CREATE TABLE users (
    id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    email VARCHAR(50) DEFAULT NULL
);

INSERT INTO users (username, password) VALUES
('admin', MD5('phatadmin'));

CREATE TABLE posts (
    id INT AUTO_INCREMENT PRIMARY KEY,
    content TEXT
);

INSERT INTO posts (content) VALUES ('Welcome to the SQL Injection Lab!');
