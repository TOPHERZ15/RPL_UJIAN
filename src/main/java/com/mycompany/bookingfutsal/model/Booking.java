package com.mycompany.bookingfutsal.model;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.*;

@Entity
@Table(name = "booking")
public class Booking implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int id;

    @Column(name = "nama_penyewa", nullable = false)
    private String namaPenyewa;

    @Column(name = "no_hp")
    private String noHp;

    @Temporal(TemporalType.DATE)
    @Column(name = "tanggal_main")
    private Date tanggalMain;

    @Column(name = "jam_mulai")
    private String jamMulai;

    @Column(name = "durasi_jam")
    private int durasiJam;

    @Column(name = "total_harga")
    private double totalHarga;

    // Relasi Many To One: Banyak Booking merujuk ke Satu Lapangan
    @ManyToOne 
    @JoinColumn(name = "id_lapangan", nullable = false)
    private Lapangan lapangan;

    // --- CONSTRUCTOR KOSONG ---
    public Booking() {
    }

    // --- GETTER & SETTER ---
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNamaPenyewa() {
        return namaPenyewa;
    }

    public void setNamaPenyewa(String namaPenyewa) {
        this.namaPenyewa = namaPenyewa;
    }

    public String getNoHp() {
        return noHp;
    }

    public void setNoHp(String noHp) {
        this.noHp = noHp;
    }

    public Date getTanggalMain() {
        return tanggalMain;
    }

    public void setTanggalMain(Date tanggalMain) {
        this.tanggalMain = tanggalMain;
    }

    public String getJamMulai() {
        return jamMulai;
    }

    public void setJamMulai(String jamMulai) {
        this.jamMulai = jamMulai;
    }

    public int getDurasiJam() {
        return durasiJam;
    }

    public void setDurasiJam(int durasiJam) {
        this.durasiJam = durasiJam;
    }

    public double getTotalHarga() {
        return totalHarga;
    }

    public void setTotalHarga(double totalHarga) {
        this.totalHarga = totalHarga;
    }

    public Lapangan getLapangan() {
        return lapangan;
    }

    public void setLapangan(Lapangan lapangan) {
        this.lapangan = lapangan;
    }
}