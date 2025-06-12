
# Faviloka

Faviloka adalah aplikasi berbasis web dan mobile yang digunakan untuk memfasilitasi transaksi pembelian tiket transportasi travel dan pemesanan ruangan hotel. Aplikasi ini menghubungkan pengguna (user) dengan penyedia layanan (service provider) secara langsung dalam satu platform. Pengguna dapat mencari layanan, melakukan booking, membatalkan pesanan, hingga meminta refund, sedangkan penyedia layanan dapat mengatur layanan yang tersedia seperti nama, lokasi, harga, dan jumlah unit layanan.

## Pembagian Tugas
![image](https://github.com/user-attachments/assets/fa45893b-e983-442f-a7ae-5c42d40e2f05)

## Features

- Main Menu
![Screenshot 2025-06-12 160215](https://github.com/user-attachments/assets/7a907490-6329-4574-b2d4-978f512768cd)
- Login
![Screenshot 2025-06-12 161333](https://github.com/user-attachments/assets/d0fea1b0-d57b-40cb-bfeb-bcdbef3d2282)
- Register
![Screenshot 2025-06-12 160805](https://github.com/user-attachments/assets/ec4e4230-7c9a-4b7a-8cf7-e7a995d2fec1)
![Screenshot 2025-06-12 160922](https://github.com/user-attachments/assets/d126db2f-5450-4753-bd62-378d599fb6b7)
- Searching Hotel
![Screenshot 2025-06-12 194143](https://github.com/user-attachments/assets/59e9bd11-594e-4e25-bd7f-36741f19a501)
- Searching Travel
![Screenshot 2025-06-12 194029](https://github.com/user-attachments/assets/065868d4-8d6c-468b-9c4f-199284f3d46d)
- Mengakses FAQ
![Screenshot 2025-06-12 162120](https://github.com/user-attachments/assets/828fd4b6-ed5e-4284-a5db-affc3106dd39)
- Mengakses History (Hanya Front-End)
![Screenshot 2025-06-12 161235](https://github.com/user-attachments/assets/b423e8fa-c7d7-44b6-99d7-c4fc8985a7e9)
- Booking Kamar Hotel
![Screenshot 2025-06-12 183634](https://github.com/user-attachments/assets/463d2a92-3e5a-4cb0-b099-bf8acae9469e)
![Screenshot 2025-06-12 183719](https://github.com/user-attachments/assets/99534df3-d28f-476a-89fb-8980a7f2e43e)
![Screenshot 2025-06-12 183812](https://github.com/user-attachments/assets/675cffb4-c37b-495b-83bd-89415f5a4b99)
- Booking Tiket Travel
![Screenshot 2025-06-12 162057](https://github.com/user-attachments/assets/9d50149a-ff58-4f09-9cc0-49c1807c717d)
- Membatalkan Pesanan
![Screenshot 2025-06-12 172030](https://github.com/user-attachments/assets/5bbbf4cd-7b95-4eea-b181-424c6d4160bc)
- Melakukan Pembayaran (Hanya Front-End)
![Screenshot 2025-06-12 183957](https://github.com/user-attachments/assets/81f67d8b-802a-4c25-b975-8e53d4d804a7)
![Screenshot 2025-06-12 161000](https://github.com/user-attachments/assets/3487972e-5c56-43ba-a9bc-446ec900b554)
- Melakukan Filter Searching Kamar Hotel
![Screenshot 2025-06-12 184523](https://github.com/user-attachments/assets/ca93b8e0-0d06-4463-8a74-d0bcf1dd9af7)
- Melakukan Filter Searching Tiket Travel
![Screenshot 2025-06-12 162517](https://github.com/user-attachments/assets/7168c110-d89f-404d-8394-cb1b6e59b678)
- Melakukan Refund (Tidak diimplementasikan) 
- Melakukan Pengaturan Layanan Hotel (Tidak diimplementasikan) 
- Melakukan Pengaturan Layanan Travel (Tidak diimplementasikan)

## Tech Stack

**Operating System:** Windows

**DBMS:** SQLite Development

**Tools:** Git, GitLab, GitHub, Figma

**Tech Stack:** JavaFX, Gradle Bahasa Pemrograman: Java


## Structure

```Bash
IF2050-Faviloka/
├── .gitignore
├── .vscode/
│   └── settings.json
├── README.md
├── app/
│   ├── bin/                                   // Kumpulan Class
│   │   ├── main/
│   │   │   ├── org/
│   │   │   │   └── example/
│   │   │   │       ├── controller/
│   │   │   │       │   ├── CustomerController.class
│   │   │   │       │   └── UserController.class
│   │   │   │       ├── dao/
│   │   │   │       │   ├── KamarHotelDAO.class
│   │   │   │       │   ├── TravelDAO.class
│   │   │   │       │   └── UserDAO.class
│   │   │   │       ├── database/
│   │   │   │       │   └── DBFunctions.class
│   │   │   │       ├── model/
│   │   │   │       │   ├── KamarHotel$Room.class
│   │   │   │       │   ├── KamarHotel.class
│   │   │   │       │   ├── Travel.class
│   │   │   │       │   └── User.class
│   │   │   │       ├── App.class
│   │   │   │       └── Main.class
│   │   │   ├── sql/
│   │   │   │   └── schema.sql
│   │   │   └── style/
│   │   │       ├── header.css
│   │   │       └── register.css
│   │   └── test/
│   │       └── org/
│   │           └── example/
│   │               └── AppTest.class
│   └── src/
│       ├── main/
│       │   ├── java/
│       │   │   └── org/
│       │   │       └── example/
│       │   │           ├── controller/     //Tempat menyimpan class Controller (fitur utama)
│       │   │           │   ├── CustomerController.java
│       │   │           │   └── UserController.java
│       │   │           ├── dao/            //Kumpulan method untuk mengakses database
│       │   │           │   ├── KamarHotelDAO.java
│       │   │           │   ├── TravelDAO.java
│       │   │           │   └── UserDAO.java
│       │   │           ├── database/       //Akses Database
│       │   │           │   └── DBFunctions.java
│       │   │           ├── model/          //Kelas Objek
│       │   │           │   ├── KamarHotel.java
│       │   │           │   ├── Travel.java
│       │   │           │   └── User.java
│       │   │           ├── App.java
│       │   │           └── Main.java       //Kode Utama
│       │   └── resources/
│       │       ├── font/
│       │       ├── images/                 // Kumpulan gambar
│       │       │   └── hotel_images/
│       │       ├── sql/                    
│       │       │   └── schema.sql          // Query untuk inisialisasi SQL
│       │       ├── style/                  // Asset dalam tampilan FrontEnd
│       │       |   ├── header.css
│       │       |   └── register.css
│       │       └── view/                   // Konten untuk FrontEnd
│       │           ├── CustomerView.fxml
│       │           ├── LoginView.fxml
│       │           └── RegisterView.fxml
│       └── test/
│           └── java/
│               └── org/
│                   └── example/
│                       └── AppTest.java
├── docs/
│   ├── K2M_HIUPL.docx
│   └── K2M_HIUPL.pdf
├── gradle/
│   ├── wrapper/
│   │   └── gradle-wrapper.properties
│   └── libs.versions.toml
└── gradle.properties
```
## Run Locally

Clone proyek

```bash
  git clone https://github.com/DerickAmadeus/IF2050-Faviloka.git
```

Pergi ke direktori proyek

```bash
  cd IF2050-Faviloka
```

Run Program

```bash
  ./gradlew run
```

## Faviloka.db table


**Table users**
| Atribut  | Tipe Data |
| ------------- | ------------- |
| id  | INTEGER  |
| username  | TEXT  |
| password  | TEXT  |
| name | TEXT  |
| nomor_hp  | TEXT  |
| email  | TEXT  |
| created_at  | DATETIME  |

**Table hotel**
| Atribut  | Tipe Data |
| ------------- | ------------- |
| id  | INTEGER  |
| nama_hotel  | TEXT  |
| rating  | REAL  |
| lokasi | TEXT  |
| gambar_utama_url  | TEXT  |

**Table gambar_hotel**
| Atribut  | Tipe Data |
| ------------- | ------------- |
| id  | INTEGER  |
| hotel_id  | INTEGER  |
| image_url  | TEXT  |

**Table kamar**
| Atribut  | Tipe Data |
| ------------- | ------------- |
| id  | INTEGER  |
| hotel_id  | INTEGER  |
| nama_kamar  | TEXT  |
| harga  |  INTEGER  |
| gambar_url  | TEXT  |

**Table travel**
| Atribut  | Tipe Data |
| ------------- | ------------- |
| id  | INTEGER  |
| nama_travel  | TEXT  |
| origin  | TEXT  |
| destination  |  TEXT  |
| tanggal_berangkat  | DATE  |
| waktu_berangkat  | TIME  |
| waktu_tiba  | TIME  |
| harga  | INTEGER  | 


## Authors

- [@Wilson](https://github.com/18223012Wilson)
- [@Favian Rafi Laftiyanto](https://github.com/Cirrofy)
- [@Ahmad Evander Ruizhi Xavier](https://github.com/evanderruizhix)
- [@Mahesa Satria Prayata](https://github.com/echaa0018)
- [@Rafli Dwi Nugraha](https://github.com/Raflind)
- [@Derick Amadeus Budiono](https://github.com/DerickAmadeus)

