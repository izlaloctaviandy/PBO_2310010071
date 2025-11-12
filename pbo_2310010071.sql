-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Nov 06, 2025 at 10:00 AM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `pbo_2310010071`
--

-- --------------------------------------------------------

--
-- Table structure for table `admin`
--

CREATE TABLE `admin` (
  `username` varchar(30) NOT NULL,
  `password` varchar(255) NOT NULL,
  `nama_lengkap` varchar(100) NOT NULL,
  `level` enum('admin','operator') DEFAULT 'admin'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Table structure for table `blok`
--

CREATE TABLE `blok` (
  `id_blok` int(11) NOT NULL,
  `id_perkebunan` int(11) NOT NULL,
  `kode_blok` varchar(10) NOT NULL,
  `luas_ha` decimal(10,2) NOT NULL,
  `jumlah_pohon` int(11) NOT NULL,
  `usia_rata_rata_tahun` decimal(4,1) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Table structure for table `pemupukan`
--

CREATE TABLE `pemupukan` (
  `id_pemupukan` int(11) NOT NULL,
  `id_blok` int(11) NOT NULL,
  `tanggal_pemupukan` date NOT NULL,
  `jenis_pupuk` varchar(50) NOT NULL,
  `dosis_kg_per_ha` decimal(8,2) NOT NULL,
  `keterangan` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Table structure for table `perkebunan`
--

CREATE TABLE `perkebunan` (
  `id_perkebunan` int(11) NOT NULL,
  `nama_perkebunan` varchar(100) NOT NULL,
  `lokasi` varchar(100) NOT NULL,
  `luas_ha` decimal(10,2) NOT NULL,
  `jenis_tanah` varchar(50) NOT NULL,
  `keterangan` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

-- --------------------------------------------------------

--
-- Table structure for table `tanaman_sawit`
--

CREATE TABLE `tanaman_sawit` (
  `id_tanaman` int(11) NOT NULL,
  `id_blok` int(11) NOT NULL,
  `jenis_bibit` varchar(50) NOT NULL,
  `tahun_tanam` year(4) NOT NULL,
  `keterangan` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Indexes for dumped tables
--

--
-- Indexes for table `admin`
--
ALTER TABLE `admin`
  ADD PRIMARY KEY (`username`);

--
-- Indexes for table `blok`
--
ALTER TABLE `blok`
  ADD PRIMARY KEY (`id_blok`),
  ADD KEY `id_perkebunan` (`id_perkebunan`);

--
-- Indexes for table `pemupukan`
--
ALTER TABLE `pemupukan`
  ADD PRIMARY KEY (`id_pemupukan`),
  ADD KEY `id_blok` (`id_blok`);

--
-- Indexes for table `perkebunan`
--
ALTER TABLE `perkebunan`
  ADD PRIMARY KEY (`id_perkebunan`);

--
-- Indexes for table `tanaman_sawit`
--
ALTER TABLE `tanaman_sawit`
  ADD PRIMARY KEY (`id_tanaman`),
  ADD KEY `id_blok` (`id_blok`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `blok`
--
ALTER TABLE `blok`
  MODIFY `id_blok` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `pemupukan`
--
ALTER TABLE `pemupukan`
  MODIFY `id_pemupukan` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `perkebunan`
--
ALTER TABLE `perkebunan`
  MODIFY `id_perkebunan` int(11) NOT NULL AUTO_INCREMENT;

--
-- AUTO_INCREMENT for table `tanaman_sawit`
--
ALTER TABLE `tanaman_sawit`
  MODIFY `id_tanaman` int(11) NOT NULL AUTO_INCREMENT;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `blok`
--
ALTER TABLE `blok`
  ADD CONSTRAINT `blok_ibfk_1` FOREIGN KEY (`id_perkebunan`) REFERENCES `perkebunan` (`id_perkebunan`) ON UPDATE CASCADE;

--
-- Constraints for table `pemupukan`
--
ALTER TABLE `pemupukan`
  ADD CONSTRAINT `pemupukan_ibfk_1` FOREIGN KEY (`id_blok`) REFERENCES `blok` (`id_blok`) ON UPDATE CASCADE;

--
-- Constraints for table `tanaman_sawit`
--
ALTER TABLE `tanaman_sawit`
  ADD CONSTRAINT `tanaman_sawit_ibfk_1` FOREIGN KEY (`id_blok`) REFERENCES `blok` (`id_blok`) ON UPDATE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
