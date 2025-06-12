-- Membuat tabel pengguna
CREATE TABLE IF NOT EXISTS users (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    username TEXT NOT NULL UNIQUE,
    password TEXT NOT NULL,
    name TEXT,
    nomor_hp TEXT,
    email TEXT UNIQUE,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
);

-- Tabel utama untuk hotel, namanya 'hotel' agar konsisten
CREATE TABLE IF NOT EXISTS hotel (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nama_hotel TEXT NOT NULL,
    rating REAL NOT NULL,
    lokasi TEXT,
    gambar_utama_url TEXT
);

-- Tabel untuk menyimpan banyak gambar per hotel, merujuk ke tabel 'hotel'
CREATE TABLE IF NOT EXISTS gambar_hotel (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    hotel_id INTEGER NOT NULL,
    image_url TEXT NOT NULL,
    FOREIGN KEY(hotel_id) REFERENCES hotel(id) ON DELETE CASCADE
);

-- Tabel untuk menyimpan banyak kamar per hotel, merujuk ke tabel 'hotel'
CREATE TABLE IF NOT EXISTS kamar (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    hotel_id INTEGER NOT NULL,
    nama_kamar TEXT NOT NULL,
    harga INTEGER NOT NULL,
    gambar_url TEXT,
    FOREIGN KEY(hotel_id) REFERENCES hotel(id) ON DELETE CASCADE
);

-- Tabel travel dengan sintaksis yang sudah diperbaiki
CREATE TABLE IF NOT EXISTS travel (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nama_travel TEXT NOT NULL,
    origin TEXT,
    destination TEXT,
    tanggal_berangkat DATE,
    waktu_berangkat TIME,
    waktu_tiba TIME,
    harga INTEGER
);