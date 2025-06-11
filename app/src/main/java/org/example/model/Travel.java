package org.example.model;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashSet;
import java.util.Set;

public class Travel {
    private String id; // kode perjalanan (opsional)
    private String origin; // titik keberangkatan
    private String destination; // titik tujuan
    private LocalDate date; // tanggal berangkat
    private LocalTime departTime; // jam berangkat
    private LocalTime arriveTime; // jam tiba
    private String provider; // nama shuttle / PO
    private int price; // harga dalam Rupiah
    private int remainingSeat; // sisa kursi
    private Set<Integer> selectedSeats = new HashSet<>();
    private Set<Integer> bookedSeats = new HashSet<>();

    public Travel(String id, String origin, String destination,
            LocalDate date, LocalTime departTime, LocalTime arriveTime,
            String provider, int price) {
        this.id = id;
        this.origin = origin;
        this.destination = destination;
        this.date = date;
        this.departTime = departTime;
        this.arriveTime = arriveTime;
        this.provider = provider;
        this.price = price;
        this.remainingSeat = 14;
    }

    /* —— GETTER saja dulu; tambahkan setter bila perlu —— */
    public String getId() {
        return id;
    }

    public String getOrigin() {
        return origin;
    }

    public String getDestination() {
        return destination;
    }

    public LocalDate getDate() {
        return date;
    }

    public LocalTime getDepartTime() {
        return departTime;
    }

    public LocalTime getArriveTime() {
        return arriveTime;
    }

    public String getProvider() {
        return provider;
    }

    public int getPrice() {
        return price;
    }

    public Set<Integer> getSelectedSeats() {
        return selectedSeats;
    }

    public Set<Integer> getBookedSeats() {
        return bookedSeats;
    }

    public void toggleSeat(int seatNumber) {
        if (bookedSeats.contains(seatNumber)) {
            // Seharusnya tidak terjadi jika tombol dinonaktifkan, tapi ini untuk keamanan
            System.out.println("Kursi " + seatNumber + " sudah ditempati.");
            return;
        }
        if (selectedSeats.contains(seatNumber)) {
            selectedSeats.remove(seatNumber);
        } else {
            selectedSeats.add(seatNumber);
        }
    }

    public void bookSelectedSeats() {
        // Tambahkan semua kursi yang dipilih ke daftar kursi yang sudah di-booking
        this.bookedSeats.addAll(this.selectedSeats);
        // Kosongkan daftar kursi yang dipilih untuk transaksi berikutnya
        this.selectedSeats.clear();
    }

    public int getRemainingSeat() {
        // Sisa kursi adalah 14 (total kursi) dikurangi jumlah kursi yang sudah di-booking.
        return 14 - this.bookedSeats.size();
    }
}
