CREATE DATABASE bankdb;
USE bankdb;

CREATE TABLE account (
  acc_no INT PRIMARY KEY,
  name VARCHAR(50),
  balance DOUBLE
);

INSERT INTO account VALUES (101,'Ravi',2000);

