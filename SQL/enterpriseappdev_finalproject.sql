-- phpMyAdmin SQL Dump
-- version 5.2.3
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1:3306
-- Generation Time: Dec 06, 2026 at 07:24 PM
-- Server version: 8.4.7
-- PHP Version: 8.3.28

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `enterpriseappdev_finalproject`
--

-- --------------------------------------------------------

--
-- Table structure for table `student`
--

DROP TABLE IF EXISTS `student`;
CREATE TABLE IF NOT EXISTS `student` (
                                         `id` int NOT NULL AUTO_INCREMENT,
                                         `first_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
    `last_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci NOT NULL,
    `major` varchar(50) COLLATE utf8mb4_unicode_ci NOT NULL,
    PRIMARY KEY (`id`)
    ) ENGINE=InnoDB AUTO_INCREMENT=3 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `student`
--

INSERT INTO `student` (`id`, `first_name`, `last_name`, `major`) VALUES
                                                                     (1, 'Maya', 'Patel', 'Computer Science'),
                                                                     (2, 'Liam', 'O''Connor', 'Cybersecurity'),
                                                                     (3, 'Sofia', 'Ramirez', 'Information Technology'),
                                                                     (4, 'Ethan', 'Nguyen', 'Software Engineering'),
                                                                     (5, 'Ava', 'Johnson', 'Nursing'),
                                                                     (6, 'Noah', 'Williams', 'Mechanical Engineering'),
                                                                     (7, 'Isabella', 'Garcia', 'Business Administration'),
                                                                     (8, 'Mason', 'Kim', 'Computer Engineering'),
                                                                     (9, 'Olivia', 'Brown', 'Biology'),
                                                                     (10, 'Lucas', 'Martinez', 'Information Technology'),
                                                                     (11, 'Amelia', 'Davis', 'Data Science'),
                                                                     (12, 'Elijah', 'Wilson', 'Electrical Engineering'),
                                                                     (13, 'Harper', 'Anderson', 'Psychology'),
                                                                     (14, 'James', 'Thomas', 'Criminal Justice'),
                                                                     (15, 'Charlotte', 'Taylor', 'Graphic Design'),
                                                                     (16, 'Benjamin', 'Moore', 'Computer Science'),
                                                                     (17, 'Zara', 'Hussein', 'Cybersecurity'),
                                                                     (18, 'Henry', 'Jackson', 'Civil Engineering'),
                                                                     (19, 'Emily', 'White', 'Marketing'),
                                                                     (20, 'Daniel', 'Harris', 'Information Technology'),
                                                                     (21, 'Priya', 'Sharma', 'Data Science'),
                                                                     (22, 'Samuel', 'Clark', 'Chemistry'),
                                                                     (23, 'Grace', 'Lewis', 'Education'),
                                                                     (24, 'Tyler', 'Walker', 'Software Engineering');
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;