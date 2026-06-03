CREATE DATABASE PolyOE;
GO

USE PolyOE;
GO

CREATE TABLE Users(
    id NVARCHAR(20) PRIMARY KEY,
    password NVARCHAR(50) NOT NULL,
    fullname NVARCHAR(50) NOT NULL,
    email NVARCHAR(50) NOT NULL,
    admin BIT NOT NULL
);
GO

INSERT INTO Users VALUES
('U01','123','Nguyen Van Teo','teonv@fpt.edu.vn',0),
('U02','123','Nguyen Van Ti','ti@gmail.com',1),
('U03','123','Nguyen Van Ty','ty@fpt.edu.vn',0);
GO