package com.mycompany.bookingfutsal.repository;

import com.mycompany.bookingfutsal.controller.HibernateUtil;
import com.mycompany.bookingfutsal.model.Booking;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class BookingRepository {
    
    public void save(Booking booking) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        
        session.save(booking);
        
        tx.commit();
        session.close();
    }
    
   // PERBAIKAN FUNGSI HAPUS (Delete by ID)
    public void delete(int id) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction tx = session.beginTransaction();
        
        // 1. Cari dulu data aslinya di database berdasarkan ID
        Booking b = session.get(Booking.class, id);
        
        // 2. Jika datanya ketemu, baru dihapus
        if (b != null) {
            session.delete(b);
        }
        
        tx.commit();
        session.close();
    }
    
    public List<Booking> findAll() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        // Mengambil data Booking
        Query query = session.createQuery("FROM Booking");
        List<Booking> list = query.list();
        
        session.close();
        return list;
    }
}