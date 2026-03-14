CREATE DATABASE fsadexam;

USE fsadexam;

CREATE TABLE movie(
 id INT PRIMARY KEY AUTO_INCREMENT,
 name VARCHAR(100),
 releasedate DATE,
 status VARCHAR(50),
 rating DOUBLE
);