-- Library Database Setup Script
-- Run this script in MySQL to create the complete database structure

-- Create the database
CREATE DATABASE IF NOT EXISTS library_db;
USE library_db;

-- Create books table
CREATE TABLE IF NOT EXISTS books (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    author VARCHAR(255) NOT NULL,
    issued BOOLEAN NOT NULL DEFAULT FALSE
);

-- Insert famous books (sample data)
INSERT INTO books (name, author, issued) VALUES
('The Alchemist', 'Paulo Coelho', false),
('Harry Potter and the Sorcerer\'s Stone', 'J.K. Rowling', false),
('The Hobbit', 'J.R.R. Tolkien', false),
('To Kill a Mockingbird', 'Harper Lee', false),
('Pride and Prejudice', 'Jane Austen', false),
('The Great Gatsby', 'F. Scott Fitzgerald', false),
('1984', 'George Orwell', false),
('The Catcher in the Rye', 'J.D. Salinger', false),
('The Kite Runner', 'Khaled Hosseini', false),
('The Lord of the Rings', 'J.R.R. Tolkien', false);

-- Display the created database info
SELECT 'Database setup complete!' AS status;
SELECT COUNT(*) as total_books FROM books;
SELECT * FROM books;
