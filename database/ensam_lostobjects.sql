-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Hôte : 127.0.0.1:3306
-- Généré le : ven. 09 jan. 2026 à 20:17
-- Version du serveur : 9.1.0
-- Version de PHP : 8.3.14

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de données : `ensam_lostobjects`
--

-- --------------------------------------------------------

--
-- Structure de la table `lost_object`
--

DROP TABLE IF EXISTS `lost_object`;
CREATE TABLE IF NOT EXISTS `lost_object` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `description` varchar(255) DEFAULT NULL,
  `found_date` date DEFAULT NULL,
  `image_path` varchar(255) DEFAULT NULL,
  `location` varchar(255) DEFAULT NULL,
  `type` enum('ELECTRONICS','CLOTHING','SCHOOL_SUPPLIES','PERSONAL_ITEMS','OTHER') DEFAULT NULL,
  `student_id` bigint DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `FK2yvd7tnd602ylb2ur3fjv9ofk` (`student_id`)
) ENGINE=InnoDB AUTO_INCREMENT=14 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Déchargement des données de la table `lost_object`
--

INSERT INTO `lost_object` (`id`, `description`, `found_date`, `image_path`, `location`, `type`, `student_id`) VALUES
(1, 'l9it had chargeur f salle detude', '2026-01-08', '/uploads/a476c8ab-e14e-43d0-8c5e-3120562cc790_WhatsApp Image 2025-12-29 at 19.42.23.jpeg', 'salle d\'etude', 'ELECTRONICS', 1),
(2, 'kan f salle detude', '2026-01-07', '/uploads/edba2ac1-ac02-481b-89fa-cddc9c347237_WhatsApp Image 2025-12-29 at 19.42.21.jpeg', 'salle d\'etude', 'SCHOOL_SUPPLIES', 1),
(3, 'hada l9ito f tabla f salle detude jiht bibliotheque', '2026-01-06', '/uploads/2a0fb709-0ce3-4e95-bd0c-340925150349_WhatsApp Image 2025-12-29 at 19.42.20.jpeg', 'salle d\'etude', 'SCHOOL_SUPPLIES', 1),
(4, 'had lcasque b9a 7da terrain volley', '2026-01-04', '/uploads/26c68b08-adb4-4029-b21b-bd696977e0fc_WhatsApp Image 2025-12-27 at 13.35.02.jpeg', 'terrain volley', 'ELECTRONICS', 2),
(5, 'chi wa7ed nsa had cable type c f salle detude', '2025-12-31', '/uploads/7a080ed4-09f8-4858-9a3e-3a5bfd96ab3f_WhatsApp Image 2025-12-24 at 18.35.48.jpeg', 'salle d\'etude', 'ELECTRONICS', 2),
(6, 'l9it had latrous f salle 1-3', '2026-01-03', '/uploads/b7aa6834-57f9-4266-9f12-2bde2bdab01b_WhatsApp Image 2025-12-24 at 17.00.21.jpeg', 'salle 1-3', 'SCHOOL_SUPPLIES', 3),
(7, 'ra kayn f buvette', '2025-12-19', '/uploads/c5455a81-58b8-4e31-82eb-52370feb2afa_WhatsApp Image 2025-12-19 at 20.12.11.jpeg', 'buvette', 'CLOTHING', 3),
(9, 'nsah chi 7ed f buvette rah 3and receptio', '2026-01-08', '/uploads/ba0f9ab9-23c7-4b6d-9e9f-c286f9b943b1_WhatsApp Image 2025-12-14 at 18.38.20.jpeg', 'buvette', 'ELECTRONICS', 5),
(11, 'l9it had les ecouteurs f salle detude ra 7tithom f reception', '2026-01-06', '/uploads/7639e63f-b20e-47a3-91a7-9c57333ccf6b_WhatsApp Image 2025-12-12 at 09.07.23.jpeg', 'salle d\'etude', 'ELECTRONICS', 6),
(13, 'l9it had telephone fsalle detude', '2026-01-09', '/uploads/2d72973f-3c38-4edc-bfdd-b79b4b49c01d_WhatsApp Image 2025-12-02 at 20.00.27.jpeg', 'salle d\'etude', 'ELECTRONICS', 13);

-- --------------------------------------------------------

--
-- Structure de la table `student`
--

DROP TABLE IF EXISTS `student`;
CREATE TABLE IF NOT EXISTS `student` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `email` varchar(255) DEFAULT NULL,
  `full_name` varchar(255) DEFAULT NULL,
  `major` enum('IAGI','GSI','MSEI','GSMI','GMAA','GEM','CSC') DEFAULT NULL,
  `password` varchar(255) DEFAULT NULL,
  `phone_number` varchar(255) DEFAULT NULL,
  `role` enum('ADMIN','STUDENT') DEFAULT NULL,
  `academic_year` enum('API1','API2','CI1','CI2','CI3') DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UKfe0i52si7ybu0wjedj6motiim` (`email`)
) ENGINE=InnoDB AUTO_INCREMENT=14 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Déchargement des données de la table `student`
--

INSERT INTO `student` (`id`, `email`, `full_name`, `major`, `password`, `phone_number`, `role`, `academic_year`) VALUES
(1, 'amineaitlahcen652@gmail.com', 'amine ait lahcen', 'GSI', '$2a$10$F.Ad7UeU0D87JhGxKoFyj.uXUM/659YTbsQH3Wro17m5o8eVSlsG.', '0655498773', 'ADMIN', 'CI2'),
(2, 'mohammedtahasanir2004@gmail.com', 'mohammed taha sanir', 'IAGI', '$2a$10$Si2zlmDvGXsImnkBEosW6OhmPlX6R7NMnYoIvNRjJjnDuXS4p1u4K', '0650413713', 'STUDENT', 'CI2'),
(3, 'imadeddineoukrati11@gmail.com', 'imad eddine oukrati', 'IAGI', '$2a$10$kk9T5jYHnezyurzVwExiO.wzmumiPRocciqkmQ1eKuvkQuw/GDCx6', '0618194533', 'STUDENT', 'CI2'),
(4, 'abdellah_moghandez@gmail.com', 'abdellah moghandez', 'CSC', '$2a$10$JEyCs83R2kYfDL7JnExTE..YRmbo1hS2MseuTebDv39tyfz8bNpk6', '0638299531', 'STUDENT', 'CI1'),
(5, 'aymaneelhilali33@gmail.com', 'aymane elhilali', NULL, '$2a$10$8LFCa8ThO7ESpYYmC0h3Pu1HjbaLJiuBueoYJ0VAgqsfmmKUcJDoC', '0719151123', 'STUDENT', 'API2'),
(6, 'houssamelmaleh66@gmail.com', 'houssam el maleh', NULL, '$2a$10$VKqYBvS2nGSOyudiZq0j6.EbGgPp5ZzH2P6gPoWOZD8uzGCeMwQ4u', '0654106913', 'STUDENT', 'API1'),
(13, 'amineal2004@gmail.com', 'amine al', 'IAGI', '$2a$10$oaPfzjG/HnzPW1UjgbsDP.4pZjxUaSFg/.r0nj.6WckFyVqBjR3f2', '0674106913', 'STUDENT', 'CI2');

--
-- Contraintes pour les tables déchargées
--

--
-- Contraintes pour la table `lost_object`
--
ALTER TABLE `lost_object`
  ADD CONSTRAINT `FK2yvd7tnd602ylb2ur3fjv9ofk` FOREIGN KEY (`student_id`) REFERENCES `student` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
