package com.mycompany.bookingfutsal.repository;

import com.mycompany.bookingfutsal.controller.HibernateUtil;
import com.mycompany.bookingfutsal.model.Lapangan;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class LapanganRepository {
    
    // 1. FUNGSI SIMPAN ATAU UPDATE DATA
    public void saveOrUpdate(Lapangan lapangan) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        
        session.saveOrUpdate(lapangan); // Otomatis simpan jika baru, update jika ada ID
        
        tx.commit();
        session.close();
    }
    
    // 2. FUNGSI HAPUS DATA
   // PERBAIKAN FUNGSI HAPUS (Delete by ID)
    public void delete(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        
        // 1. Cari dulu datanya di database berdasarkan ID
        Lapangan lap = session.get(Lapangan.class, id);
        
        // 2. Jika datanya ketemu, baru dihapus
        if (lap != null) {
            session.delete(lap);
        }
        
        tx.commit();
        session.close();
    }    
    // 3. FUNGSI AMBIL SEMUA DATA (Untuk ditampilkan di Tabel)
    public List<Lapangan> findAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        // HQL (Hibernate Query Language) - Menggunakan nama Class, bukan nama Tabel
        Query query = session.createQuery("FROM Lapangan");
        List<Lapangan> list = query.list();
        
        session.close();
        return list;
    }
}