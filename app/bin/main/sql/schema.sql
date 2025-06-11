CREATE TABLE IF NOT EXISTS users (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    username TEXT NOT NULL UNIQUE,
    password TEXT NOT NULL,
    name TEXT,
    nomor_hp TEXT,
    email TEXT UNIQUE,
    created_at DATETIME DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS kamar_hotel (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nama_hotel TEXT NOT NULL,
    rating REAL NOT NULL,
    lokasi TEXT,
    image_path TEXT
);

CREATE TABLE IF NOT EXIST travel(
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    nama_travel TEXT NOT NULL,
    rating REAL NOT NULL,
    lokasi TEXT,
    image_path TEXT
);
