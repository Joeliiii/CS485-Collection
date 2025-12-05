DROP DATABASE IF EXISTS games_collection;
CREATE DATABASE games_collection
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_0900_ai_ci;

USE games_collection;

-- Remove old table if re-running script
DROP TABLE IF EXISTS Genre;

-- Create Genre table
CREATE TABLE Genre (
                       Genre_ID INT AUTO_INCREMENT,
                       Name VARCHAR(100) NOT NULL,
                       Description VARCHAR(300),
                       CONSTRAINT PK_Genre PRIMARY KEY (Genre_ID)
);

-- Insert sample data
INSERT INTO Genre (Name, Description) VALUES
                                          ('Shooter', 'Action shooting gameplay'),
                                          ('Action-Adventure', 'Exploration, combat, puzzle solving');

