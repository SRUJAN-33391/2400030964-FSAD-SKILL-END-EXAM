package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ClientDemo {

    public static void main(String[] args) {
        // Disable some verbose hibernate logging for clearer output
        Logger.getLogger("org.hibernate").setLevel(Level.WARNING);

        SessionFactory sessionFactory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();

        // 1. Insert a new record
        System.out.println("--- 1. Inserting a new record ---");
        Long generatedId = insertRecord(sessionFactory);

        if (generatedId != null) {
            // 2. Update fields such as Name or Status based on the ID
            System.out.println("\n--- 2. Updating the record with ID " + generatedId + " ---");
            updateRecord(sessionFactory, generatedId, "Updated Customer Name", "Inactive");
        }

        sessionFactory.close();
    }

    public static Long insertRecord(SessionFactory sessionFactory) {
        Session session = sessionFactory.openSession();
        Transaction transaction = null;
        Long id = null;

        try {
            transaction = session.beginTransaction();

            CustomerAccount account = new CustomerAccount();
            account.setName("John Doe");
            account.setDescription("Premium Savings Account");
            account.setDate(new Date());
            account.setStatus("Active");
            account.setBalance(1500.50);

            session.save(account);
            
            transaction.commit();
            id = account.getId();
            System.out.println("Record inserted successfully with ID: " + id);
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
        }
        return id;
    }

    public static void updateRecord(SessionFactory sessionFactory, Long id, String newName, String newStatus) {
        Session session = sessionFactory.openSession();
        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();

            // Retrieve the record by ID
            CustomerAccount account = session.get(CustomerAccount.class, id);

            if (account != null) {
                System.out.println("Before Update: Name=" + account.getName() + " | Status=" + account.getStatus());
                
                // Update fields
                account.setName(newName);
                account.setStatus(newStatus);
                
                // Save changes (Hibernate automatically detects the changes and updates the record)
                session.update(account);
                
                transaction.commit();
                System.out.println("Record updated successfully!");
                System.out.println("After Update: Name=" + account.getName() + " | Status=" + account.getStatus());
            } else {
                System.out.println("Record with ID " + id + " not found.");
            }

        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        } finally {
            session.close();
        }
    }
}
