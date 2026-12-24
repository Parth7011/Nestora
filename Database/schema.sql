-- Nestora bootstrap for MySQL 8. Existing tables and data are left intact.
CREATE DATABASE IF NOT EXISTS pms
    CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci;
USE pms;

-- The customer form inserts all nine values in this order.
CREATE TABLE IF NOT EXISTS Customer (
    mobile  VARCHAR(12) PRIMARY KEY,
    cname   VARCHAR(30),
    address VARCHAR(100),
    city    VARCHAR(30),
    email   VARCHAR(50),
    ctype   VARCHAR(30),
    pic     MEDIUMBLOB,
    acard   MEDIUMBLOB,
    doe     DATE
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS properties (
    rid        INT AUTO_INCREMENT PRIMARY KEY,
    mobile     VARCHAR(12) NOT NULL,
    location   VARCHAR(50) NOT NULL,
    area       VARCHAR(30),
    city       VARCHAR(30),
    size       FLOAT,
    front      FLOAT,
    rear       FLOAT,
    leftside   FLOAT,
    rightside  FLOAT,
    direction  VARCHAR(30),
    proptype   VARCHAR(30),
    constype   VARCHAR(30),
    approvedby VARCHAR(50),
    price      DECIMAL(15,2),
    otherinfo  VARCHAR(50),
    pic1       MEDIUMBLOB,
    pic2       MEDIUMBLOB,
    status     VARCHAR(20) DEFAULT 'Active'
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS Deals (
    pid           INT AUTO_INCREMENT PRIMARY KEY,
    rid           INT NOT NULL,
    seller        VARCHAR(30),
    sellerContact VARCHAR(15),
    buyer         VARCHAR(30),
    buyerContact  VARCHAR(15),
    finalAmt      DECIMAL(15,2),
    downPmt       DECIMAL(15,2),
    totalcom      DECIMAL(15,2),
    adv           DECIMAL(15,2),
    bal           DECIMAL(15,2),
    dtOfDeal      DATE,
    dtOfReg       DATE,
    status        VARCHAR(15),
    CONSTRAINT uq_deal_property UNIQUE (rid),
    FOREIGN KEY (rid) REFERENCES properties (rid)
) ENGINE=InnoDB;

-- Create the first application login locally as described in README.md.
CREATE TABLE IF NOT EXISTS users (
    id       INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL
) ENGINE=InnoDB;
