package org.example.model;

import java.time.LocalDate;
import java.time.LocalTime;

public class Travel {
    private String id;               // kode perjalanan (opsional)
    private String origin;           // titik keberangkatan
    private String destination;      // titik tujuan
    private LocalDate date;          // tanggal berangkat
    private LocalTime departTime;    // jam berangkat
    private LocalTime arriveTime;    // jam tiba
    private String provider;         // nama shuttle / PO
    private int price;               // harga dalam Rupiah
    private int remainingSeat;       // sisa kursi

    public Travel(String id, String origin, String destination,
                  LocalDate date, LocalTime departTime, LocalTime arriveTime,
                  String provider, int price, int remainingSeat) {
        this.id = id;
        this.origin = origin;
        this.destination = destination;
        this.date = date;
        this.departTime = departTime;
        this.arriveTime = arriveTime;
        this.provider = provider;
        this.price = price;
        this.remainingSeat = remainingSeat;
    }

    /* —— GETTER saja dulu; tambahkan setter bila perlu —— */
    public String getId()            { return id; }
    public String getOrigin()        { return origin; }
    public String getDestination()   { return destination; }
    public LocalDate getDate()       { return date; }
    public LocalTime getDepartTime() { return departTime; }
    public LocalTime getArriveTime() { return arriveTime; }
    public String getProvider()      { return provider; }
    public int getPrice()            { return price; }
    public int getRemainingSeat()    { return remainingSeat; }
}
