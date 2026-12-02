-- ============================================================
-- CSC584 Individual Assignment 2 - Profile Management System
-- Database : StudentProfilesDB
-- Table    : Profile
-- Works on Java DB (Derby) and MySQL.
--
-- Java DB (NetBeans): create the database "StudentProfilesDB"
--   (user: app / password: app) from the Services tab, connect to it,
--   then run this script.
-- MySQL: uncomment the next two lines first.
--   CREATE DATABASE IF NOT EXISTS StudentProfilesDB;
--   USE StudentProfilesDB;
-- ============================================================

CREATE TABLE Profile (
    studentID    VARCHAR(20)  NOT NULL PRIMARY KEY,
    name         VARCHAR(100) NOT NULL,
    programme    VARCHAR(100) NOT NULL,
    email        VARCHAR(100) NOT NULL,
    hobbies      VARCHAR(255),
    introduction VARCHAR(500)
);

-- Sample records (optional)
INSERT INTO Profile (studentID, name, programme, email, hobbies, introduction)
VALUES ('2024123456', 'Aisyah Rahman', 'Bachelor of Computer Science (Hons.)', 'aisyah@student.uitm.edu.my', 'Reading, Badminton', 'I enjoy solving problems and learning new programming languages.');

INSERT INTO Profile (studentID, name, programme, email, hobbies, introduction)
VALUES ('2024654321', 'Daniel Lim', 'Bachelor of Information Systems (Hons.)', 'daniel@student.uitm.edu.my', 'Gaming, Photography', 'Interested in databases and web development.');
