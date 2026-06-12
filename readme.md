Gestion de Parking
Description
Gestion de Parking est une application de bureau développée en Java Swing permettant de gérer les entrées et sorties des véhicules dans un parking d'entreprise. L'application utilise MySQL pour le stockage des données et intègre un système de QR Code pour l'identification rapide des véhicules.
Le système permet la gestion des utilisateurs, des véhicules, des places de parking, des stationnements, des statistiques et des rapports, tout en assurant la sécurité grâce à un système d'authentification avec gestion des rôles.
 
Fonctionnalités principales
Authentification
•	Connexion par nom d'utilisateur et mot de passe
•	Gestion des rôles (Administrateur et Agent)
•	Déconnexion sécurisée
Gestion des utilisateurs
•	Ajout d'utilisateurs
•	Modification des informations
•	Suppression avec contrôle d'intégrité
•	Gestion des résidents et visiteurs
Gestion des véhicules
•	Ajout, modification et suppression
•	Association à un utilisateur
•	Génération automatique de QR Code
•	Affichage du QR Code
Gestion du parking
•	Gestion des places de stationnement
•	Visualisation des places disponibles et occupées
Gestion des entrées
•	Enregistrement des véhicules entrants
•	Attribution automatique d'une place disponible
•	Horodatage automatique de l'entrée
Gestion des sorties
•	Enregistrement des sorties
•	Calcul automatique de la durée de stationnement
•	Calcul automatique du tarif
Historique
•	Consultation de l'historique complet des stationnements
•	Recherche des informations enregistrées
Statistiques
•	Nombre total d'utilisateurs
•	Nombre total de véhicules
•	Nombre de places disponibles
•	Nombre de places occupées
Rapports
•	Consultation globale des informations : 
o	Utilisateur
o	Véhicule
o	Place de parking
o	Entrée
o	Sortie
o	Durée
o	Tarif
QR Code
•	Génération automatique lors de l'ajout d'un véhicule
•	Lecture via webcam
•	Identification rapide des véhicules
 
Technologies utilisées
Langage
•	Java
Interface graphique
•	Java Swing
Base de données
•	MySQL
Serveur local
•	XAMPP
Bibliothèques
•	MySQL Connector/J
•	ZXing Core 3.5.4
•	ZXing JavaSE 3.5.4
•	Webcam Capture 0.3.10
•	SLF4J
•	BridJ
Environnement de développement
•	Apache NetBeans IDE
 
Structure du projet
src/
├── connexion/
├── dao/
├── model/
├── qr/
├── service/
├── util/
├── view/
└── main/
 
Base de données
Nom de la base :
parking_db

Installation de la base de données
1. Ouvrir XAMPP et démarrer MYSQL.
2. Ouvrir phpMyAdmin.
3. Créer une base de données nommée parking_db.
4. Importer le fichier parking_db.sql.
5. Configurer les parametres de connexion dans le projet Java.
6. Lancer l'application.

Tables principales :
•	compte
•	utilisateur
•	vehicule
•	parking
•	stationnement
 
Comptes de test
Administrateur :
Username : admin
Password : 1234
Rôle : admin
Agent :
Username : fahendrena
Password : fahendrena1234
Rôle : agent
 
Fonctionnement général
1.	L'utilisateur se connecte.
2.	Le système vérifie les identifiants.
3.	L'accès est accordé selon le rôle.
4.	Les utilisateurs et véhicules sont enregistrés.
5.	Un QR Code est généré pour chaque véhicule.
6.	Lors de l'entrée, une place disponible est attribuée.
7.	Lors de la sortie, la durée et le tarif sont calculés automatiquement.
8.	Toutes les opérations sont enregistrées dans l'historique.
 
Auteur
Mandrindra Andriamampitantsoa
Projet académique et personnel réalisé dans le cadre de la formation en Informatique.
 
Licence
Projet réalisé à des fins pédagogiques ,académiques et professionnel.

