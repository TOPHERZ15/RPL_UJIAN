package com.mycompany.bookingfutsal.model;

import java.io.Serializable; // <-- INI YANG MEMPERBAIKI ERROR MERAH "SERIALIZABLE"
import java.util.List;       // <-- Untuk List<Booking>
import javax.persistence.*;

@Entity
@Table(name = "lapangan")
public class Lapangan implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "nama_lapangan", nullable = false)
    private String namaLapangan;

    @Column(name = "jenis_lantai")
    private String jenisLantai;

    @Column(name = "harga_per_jam", nullable = false)
    private double hargaPerJam;
    
    // Relasi One To Many: Satu Lapangan punya banyak Booking
    @OneToMany(mappedBy = "lapangan", cascade = CascadeType.ALL)
    private List<Booking> listBooking;

    // --- CONSTRUCTOR KOSONG (Wajib untuk Hibernate) ---
    public Lapangan() {
    }

    // --- CONSTRUCTOR ISI DATA ---
    public Lapangan(String namaLapangan, String jenisLantai, double hargaPerJam) {
        this.namaLapangan = namaLapangan;
        this.jenisLantai = jenisLantai;
        this.hargaPerJam = hargaPerJam;
    }

    // --- GETTER & SETTER ---
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNamaLapangan() {
        return namaLapangan;
    }

    public void setNamaLapangan(String namaLapangan) {
        this.namaLapangan = namaLapangan;
    }

    public String getJenisLantai() {
        return jenisLantai;
    }

    public void setJenisLantai(String jenisLantai) {
        this.jenisLantai = jenisLantai;
    }

    public double getHargaPerJam() {
        return hargaPerJam;
    }

    public void setHargaPerJam(double hargaPerJam) {
        this.hargaPerJam = hargaPerJam;
    }

    public List<Booking> getListBooking() {
        return listBooking;
    }

    public void setListBooking(List<Booking> listBooking) {
        this.listBooking = listBooking;
    }
    
    // Agar saat masuk ComboBox yang muncul adalah namanya, bukan kode aneh
    @Override
    public String toString() {
        return namaLapangan; 
    }
}