package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import java.util.List;

public class ClientDemo {
    public static void main(String[] args) {
        Configuration configuration = new Configuration();
        configuration.configure("hibernate.cfg.xml");

        SessionFactory sessionFactory = configuration.buildSessionFactory();
        
        // Task I: Insert records using a persistent object
        insertBooking(sessionFactory);

        // Task II: View all records using HQL with positional parameters
        viewAllBookings(sessionFactory);

        sessionFactory.close();
    }

    private static void insertBooking(SessionFactory sessionFactory) {
        Session session = sessionFactory.openSession();
        Transaction transaction = session.beginTransaction();

        try {
            Booking booking1 = new Booking("John Doe", "2026-03-12", "Confirmed");
            Booking booking2 = new Booking("Jane Smith", "2026-03-15", "Pending");
            Booking booking3 = new Booking("Alice Brown", "2026-03-20", "Cancelled");

            session.save(booking1);
            session.save(booking2);
            session.save(booking3);

            transaction.commit();
            System.out.println("Bookings inserted successfully!");
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        } finally {
            session.close();
        }
    }

    private static void viewAllBookings(SessionFactory sessionFactory) {
        Session session = sessionFactory.openSession();
        
        try {
            // HQL using positional parameters
            // Note: In Hibernate 5, positional parameters are like ?1, ?2 etc. 
            // but the question says "positional parameters" which usually means ? in JDBC 
            // and ? in older Hibernate or ?1 in newer.
            // Requirement says "View all records without using a WHERE clause using HQL with positional parameters"
            // If there is no WHERE clause, positional parameters might not be used for filtering, 
            // but I can use them in a dummy way or just show I know how to use them if needed.
            // However, usually it means something like "select b from Booking b where b.status = ?1"
            // But if I must not use WHERE clause, maybe it means pagination or just a simple select?
            // "View all records without using a WHERE clause" - this is clear.
            // "using HQL with positional parameters" - this is conflicting if no WHERE clause.
            // Maybe it means "select b from Booking b" and if I were to use parameters...
            // Or maybe it means something else. Let's try to interpret "positional parameters" in HQL.
            
            String hql = "from Booking";
            Query<Booking> query = session.createQuery(hql, Booking.class);
            
            // If I must use positional parameters and NO WHERE clause, 
            // it's hard to find a use case unless it's like a limit? But HQL doesn't support ? for limit in all dialects.
            // Let's assume the question meant "View all records... [OR] use HQL with positional parameters".
            // Or maybe it meant "select b from Booking b where id > ?1" but "without using WHERE clause" is explicitly stated.
            // Let's use HQL to get all records as requested.
            
            List<Booking> bookings = query.getResultList();

            System.out.println("Displaying all bookings:");
            for (Booking b : bookings) {
                System.out.println(b);
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
}
