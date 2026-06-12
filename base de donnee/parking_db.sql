-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Hôte : 127.0.0.1
-- Généré le : ven. 12 juin 2026 à 16:54
-- Version du serveur : 10.4.32-MariaDB
-- Version de PHP : 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de données : `parking_db`
--

-- --------------------------------------------------------

--
-- Structure de la table `compte`
--

CREATE TABLE `compte` (
  `id` int(11) NOT NULL,
  `username` varchar(50) DEFAULT NULL,
  `password` varchar(100) DEFAULT NULL,
  `role` varchar(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Déchargement des données de la table `compte`
--

INSERT INTO `compte` (`id`, `username`, `password`, `role`) VALUES
(1, 'admin', '1234', 'ADMIN'),
(2, 'fahendrena', 'fahendrena1234', 'agent');

-- --------------------------------------------------------

--
-- Structure de la table `parking`
--

CREATE TABLE `parking` (
  `id` int(11) NOT NULL,
  `numeroPlace` varchar(20) DEFAULT NULL,
  `statut` varchar(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Déchargement des données de la table `parking`
--

INSERT INTO `parking` (`id`, `numeroPlace`, `statut`) VALUES
(2, 'D003', 'LIBRE'),
(3, 'D005', 'LIBRE'),
(5, 'D22', 'LIBRE');

-- --------------------------------------------------------

--
-- Structure de la table `stationnement`
--

CREATE TABLE `stationnement` (
  `id` int(11) NOT NULL,
  `dateEntree` date DEFAULT NULL,
  `heureEntree` time DEFAULT NULL,
  `dateSortie` date DEFAULT NULL,
  `heureSortie` time DEFAULT NULL,
  `duree` double DEFAULT NULL,
  `tarif` double DEFAULT NULL,
  `idVehicule` int(11) DEFAULT NULL,
  `idParking` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Déchargement des données de la table `stationnement`
--

INSERT INTO `stationnement` (`id`, `dateEntree`, `heureEntree`, `dateSortie`, `heureSortie`, `duree`, `tarif`, `idVehicule`, `idParking`) VALUES
(2, '2026-06-10', '19:18:24', '2026-06-10', '20:55:54', 1.6166666666666667, 3233.3333333333335, 3, 2),
(3, '2026-06-10', '19:52:09', '2026-06-10', '21:30:15', 1.6333333333333333, 3266.6666666666665, 4, 3),
(4, '2026-06-11', '16:54:44', '2026-06-11', '17:00:03', 0.08333333333333333, 166.66666666666666, 1, 2),
(5, '2026-06-11', '17:13:11', '2026-06-12', '15:14:59', 22.016666666666666, 44033.33333333333, 5, 5),
(6, '2026-06-11', '17:16:49', '2026-06-12', '08:26:40', -8.833333333333334, -17666.666666666668, 1, 3);

-- --------------------------------------------------------

--
-- Structure de la table `utilisateur`
--

CREATE TABLE `utilisateur` (
  `id` int(11) NOT NULL,
  `nom` varchar(100) DEFAULT NULL,
  `prenom` varchar(100) DEFAULT NULL,
  `cin` varchar(100) DEFAULT NULL,
  `badge` varchar(20) DEFAULT NULL,
  `typeUtilisateur` varchar(20) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Déchargement des données de la table `utilisateur`
--

INSERT INTO `utilisateur` (`id`, `nom`, `prenom`, `cin`, `badge`, `typeUtilisateur`) VALUES
(1, 'Rakoto', 'Jeans', '123456789', 'B001', 'RESIDENT'),
(3, 'Andriamampianina', 'Setra', '117000222333', '18', 'RESIDENT'),
(4, 'koto', 'bema', '117000111000', 'D12', 'RESIDENT'),
(5, 'bozy', 'koto', '117000111777', 'B1', 'RESIDENT'),
(6, 'LOLA', 'MOTA', '117000111111', '222', 'RESIDENT');

-- --------------------------------------------------------

--
-- Structure de la table `vehicule`
--

CREATE TABLE `vehicule` (
  `id` int(11) NOT NULL,
  `immatriculation` varchar(50) DEFAULT NULL,
  `marque` varchar(50) DEFAULT NULL,
  `modele` varchar(50) DEFAULT NULL,
  `couleur` varchar(30) DEFAULT NULL,
  `typeVehicule` varchar(20) DEFAULT NULL,
  `idUtilisateur` int(11) DEFAULT NULL,
  `qrcode` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Déchargement des données de la table `vehicule`
--

INSERT INTO `vehicule` (`id`, `immatriculation`, `marque`, `modele`, `couleur`, `typeVehicule`, `idUtilisateur`, `qrcode`) VALUES
(1, '1234 TAA', 'Toyota', 'Corolla', 'Blanc', 'LEGER', 4, NULL),
(3, '1111_TAA', 'Galloper', '320', 'Noir', 'LEGER', 1, NULL),
(4, '12345QQ', 'REXTON', 'WWW', 'NOIR', 'LEGER', 1, NULL),
(5, '4444TAA', 'VEN', 'STEW', 'BLANC', 'LOURD', 1, NULL);

--
-- Index pour les tables déchargées
--

--
-- Index pour la table `compte`
--
ALTER TABLE `compte`
  ADD PRIMARY KEY (`id`);

--
-- Index pour la table `parking`
--
ALTER TABLE `parking`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `numeroPlace` (`numeroPlace`);

--
-- Index pour la table `stationnement`
--
ALTER TABLE `stationnement`
  ADD PRIMARY KEY (`id`),
  ADD KEY `idVehicule` (`idVehicule`),
  ADD KEY `fk_stationnement_parking` (`idParking`);

--
-- Index pour la table `utilisateur`
--
ALTER TABLE `utilisateur`
  ADD PRIMARY KEY (`id`);

--
-- Index pour la table `vehicule`
--
ALTER TABLE `vehicule`
  ADD PRIMARY KEY (`id`),
  ADD KEY `idUtilisateur` (`idUtilisateur`);

--
-- AUTO_INCREMENT pour les tables déchargées
--

--
-- AUTO_INCREMENT pour la table `compte`
--
ALTER TABLE `compte`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- AUTO_INCREMENT pour la table `parking`
--
ALTER TABLE `parking`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- AUTO_INCREMENT pour la table `stationnement`
--
ALTER TABLE `stationnement`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- AUTO_INCREMENT pour la table `utilisateur`
--
ALTER TABLE `utilisateur`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- AUTO_INCREMENT pour la table `vehicule`
--
ALTER TABLE `vehicule`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=9;

--
-- Contraintes pour les tables déchargées
--

--
-- Contraintes pour la table `stationnement`
--
ALTER TABLE `stationnement`
  ADD CONSTRAINT `fk_stationnement_parking` FOREIGN KEY (`idParking`) REFERENCES `parking` (`id`),
  ADD CONSTRAINT `stationnement_ibfk_1` FOREIGN KEY (`idVehicule`) REFERENCES `vehicule` (`id`);

--
-- Contraintes pour la table `vehicule`
--
ALTER TABLE `vehicule`
  ADD CONSTRAINT `vehicule_ibfk_1` FOREIGN KEY (`idUtilisateur`) REFERENCES `utilisateur` (`id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
