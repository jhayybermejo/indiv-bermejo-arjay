-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Dec 20, 2026 at 02:17 PM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.1.25

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `recording_studio_db`
--

-- --------------------------------------------------------

--
-- Table structure for table `albums`
--

CREATE TABLE `albums` (
  `id` int(11) NOT NULL,
  `name` varchar(100) NOT NULL,
  `year` int(11) NOT NULL,
  `artist_id` int(11) NOT NULL,
  `is_archived` tinyint(4) NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `albums`
--

INSERT INTO `albums` (`id`, `name`, `year`, `artist_id`, `is_archived`) VALUES
(1, 'Your Universe', 2008, 1, 0),
(2, 'As The Music Plays', 2004, 2, 0),
(3, 'Soul Supremacy', 2017, 3, 0),
(4, 'Ikaw At Ako', 2016, 4, 0),
(5, 'Lola Amour', 2024, 5, 0),
(6, 'Sad Songs and Bullshit Part 1', 2023, 6, 0),
(7, 'Palabas', 2004, 7, 0),
(8, 'Kulayan Natin', 2019, 8, 0),
(9, 'Signature', 2021, 9, 0),
(10, 'Grandma', 2018, 10, 0);

-- --------------------------------------------------------

--
-- Table structure for table `artists`
--

CREATE TABLE `artists` (
  `id` int(11) NOT NULL,
  `name` varchar(100) NOT NULL,
  `is_archived` tinyint(4) NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `artists`
--

INSERT INTO `artists` (`id`, `name`, `is_archived`) VALUES
(1, 'Rico Blanco', 0),
(2, 'Bamboo', 0),
(3, 'KZ Tandingan', 0),
(4, 'TJ Monterde', 0),
(5, 'Lola Amour', 0),
(6, 'Juan Karlos', 0),
(7, 'Sponge Cola', 0),
(8, 'Munimuni', 0),
(9, 'Morissette', 0),
(10, 'Unique Salonga', 0);

-- --------------------------------------------------------

--
-- Table structure for table `playlists`
--

CREATE TABLE `playlists` (
  `id` int(11) NOT NULL,
  `name` varchar(100) NOT NULL,
  `date_created` timestamp NOT NULL DEFAULT current_timestamp(),
  `user_id` int(11) NOT NULL,
  `is_archived` tinyint(4) NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `playlists`
--

INSERT INTO `playlists` (`id`, `name`, `date_created`, `user_id`, `is_archived`) VALUES
(1, 'OPM Rock Anthems', '2026-12-01 01:00:00', 2, 0),
(2, 'Hugot & Acoustic Nights', '2026-12-02 07:30:00', 2, 0),
(3, 'Modern OPM Indie', '2026-12-05 10:45:00', 3, 0),
(4, 'Pinoy Birit Classics', '2026-12-08 03:20:00', 4, 0),
(5, 'Pang-Soundtrip Sa Traffic', '2026-12-10 09:10:00', 3, 0);

-- --------------------------------------------------------

--
-- Table structure for table `playlist_songs`
--

CREATE TABLE `playlist_songs` (
  `playlist_id` int(11) NOT NULL,
  `song_id` int(11) NOT NULL,
  `is_archived` tinyint(4) NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `playlist_songs`
--

INSERT INTO `playlist_songs` (`playlist_id`, `song_id`, `is_archived`) VALUES
(1, 1, 0),
(1, 3, 0),
(1, 4, 0),
(1, 13, 0),
(2, 6, 0),
(2, 7, 0),
(2, 8, 0),
(3, 9, 0),
(3, 10, 0),
(3, 15, 0),
(3, 19, 0),
(4, 5, 0),
(4, 17, 0),
(5, 2, 0),
(5, 11, 0),
(5, 12, 0);

-- --------------------------------------------------------

--
-- Table structure for table `songs`
--

CREATE TABLE `songs` (
  `id` int(11) NOT NULL,
  `title` varchar(150) NOT NULL,
  `genre` varchar(50) NOT NULL,
  `length` varchar(10) NOT NULL,
  `album_id` int(11) NOT NULL,
  `is_archived` tinyint(1) NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `songs`
--

INSERT INTO `songs` (`id`, `title`, `genre`, `length`, `album_id`, `is_archived`) VALUES
(1, 'Your Universe', 'Alternative Rock', '3:58', 1, 0),
(2, 'Antukin', 'Pop Rock', '4:15', 1, 0),
(3, 'Noypi', 'Pinoy Rock', '4:27', 2, 0),
(4, 'Hallelujah', 'Alternative Rock', '5:48', 2, 0),
(5, 'Mahal Ko o Mahal Ako', 'R&B / Soul', '4:31', 3, 0),
(6, 'Two Less Lonely People in the World', 'Acoustic Ballad', '4:16', 3, 0),
(7, 'Dating Tayo', 'Acoustic Pop', '4:05', 4, 0),
(8, 'Palagi', 'Ballad', '3:40', 4, 0),
(9, 'Raining in Manila', 'Funk Pop', '4:42', 5, 0),
(10, 'Fallen', 'Indie Pop', '3:22', 5, 0),
(11, 'Ere', 'Alternative Rock', '4:47', 6, 0),
(12, 'Buwan', 'Blues Rock', '5:44', 6, 0),
(13, 'Jeepney', 'Pinoy Rock', '5:16', 7, 0),
(14, 'Tuliro', 'Pop Rock', '4:12', 7, 0),
(15, 'Tahanan', 'Indie Folk', '4:50', 8, 0),
(16, 'Solomon', 'Makata Pop', '5:21', 8, 0),
(17, 'Akin Ka Na Lang', 'Pop Ballad', '4:19', 9, 0),
(18, 'Naririnig Mo Ba', 'Pop', '3:55', 9, 0),
(19, 'Sino', 'Indie Rock', '4:41', 10, 0),
(20, 'Midnight Sky', 'Alternative', '4:10', 10, 0);

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
  `id` int(11) NOT NULL,
  `username` varchar(50) NOT NULL,
  `password` varchar(255) NOT NULL,
  `email` varchar(100) NOT NULL,
  `role` varchar(10) NOT NULL DEFAULT 'USER',
  `created_at` timestamp NOT NULL DEFAULT current_timestamp(),
  `is_archived` tinyint(4) NOT NULL DEFAULT 0
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`id`, `username`, `password`, `email`, `role`, `created_at`, `is_archived`) VALUES
(1, 'admin', '$2a$14$4szH2mW6Pj66SIZ7/h.31e9elh3lhZnhO1KyHqqkfoxPIr2cU5yZO', 'admin@recordingstudio.ph', 'ADMIN', '2026-11-18 06:26:51', 0),
(2, 'user', '$2a$14$A3lIISVqdE1QP4hmTAOnre65H.3PuoRXMm.UJ9QBqqK557OXwI8hq', 'user@gmail.com', 'USER', '2026-11-18 06:26:51', 0),
(3, 'marco', 'Marco2026!', 'marco@gmail.com', 'USER', '2026-11-18 06:26:51', 0),
(4, 'claire', 'Claire2026!', 'claire@gmail.com', 'USER', '2026-11-18 06:26:51', 0);

--
-- Indexes for dumped tables
--

--
-- Indexes for table `albums`
--
ALTER TABLE `albums`
  ADD PRIMARY KEY (`id`),
  ADD KEY `fk_albums_artist` (`artist_id`);

--
-- Indexes for table `artists`
--
ALTER TABLE `artists`
  ADD PRIMARY KEY (`id`);

--
-- Indexes for table `playlists`
--
ALTER TABLE `playlists`
  ADD PRIMARY KEY (`id`),
  ADD KEY `fk_playlists_user` (`user_id`);

--
-- Indexes for table `playlist_songs`
--
ALTER TABLE `playlist_songs`
  ADD PRIMARY KEY (`playlist_id`,`song_id`),
  ADD KEY `fk_playlist_songs_song` (`song_id`);

--
-- Indexes for table `songs`
--
ALTER TABLE `songs`
  ADD PRIMARY KEY (`id`),
  ADD KEY `fk_songs_album` (`album_id`);

--
-- Indexes for table `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `username` (`username`),
  ADD UNIQUE KEY `email` (`email`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `albums`
--
ALTER TABLE `albums`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;

--
-- AUTO_INCREMENT for table `artists`
--
ALTER TABLE `artists`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;

--
-- AUTO_INCREMENT for table `playlists`
--
ALTER TABLE `playlists`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=6;

--
-- AUTO_INCREMENT for table `songs`
--
ALTER TABLE `songs`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=21;

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=5;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `albums`
--
ALTER TABLE `albums`
  ADD CONSTRAINT `fk_albums_artist` FOREIGN KEY (`artist_id`) REFERENCES `artists` (`id`) ON UPDATE CASCADE;

--
-- Constraints for table `playlists`
--
ALTER TABLE `playlists`
  ADD CONSTRAINT `fk_playlists_user` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `playlist_songs`
--
ALTER TABLE `playlist_songs`
  ADD CONSTRAINT `fk_playlist_songs_playlist` FOREIGN KEY (`playlist_id`) REFERENCES `playlists` (`id`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `fk_playlist_songs_song` FOREIGN KEY (`song_id`) REFERENCES `songs` (`id`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Constraints for table `songs`
--
ALTER TABLE `songs`
  ADD CONSTRAINT `fk_songs_album` FOREIGN KEY (`album_id`) REFERENCES `albums` (`id`) ON UPDATE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
