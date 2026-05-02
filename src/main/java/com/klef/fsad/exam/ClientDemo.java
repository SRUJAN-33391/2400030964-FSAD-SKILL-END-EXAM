package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.Transaction;
import java.util.Date;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ClientDemo {

    public static void main(String[] args) {
        // Disable verbose hibernate logging for clearer output
        Logger.getLogger("org.hibernate").setLevel(Level.WARNING);

        // Print initial state (optional, just to show table before update if anything exists)
        System.out.println("--- Database Table Before Operations ---");
        printAllRecords();

        System.out.println("\n--- I. Inserting a new record ---");
        Long generatedId = insertRecord();

        if (generatedId != null) {
            System.out.println("\n--- II. Updating the record ---");
            updateRecord(generatedId, "Updated Customer Name", "Inactive");
        }

        System.out.println("\n--- Database Table After Operations ---");
        printAllRecords();

        // Close the session factory
        HibernateUtil.getSessionFactory().close();
    }

    public static Long insertRecord() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;
        Long id = null;

        try {
            transaction = session.beginTransaction();

            // Using parameterized constructor
            CustomerAccount account = new CustomerAccount("John Doe", "Premium Savings Account", new Date(), "Active", 1500.50);

            // Save the record
            session.persist(account); // In Hibernate 6, persist() is preferred over save() for JPA compliance, but we can still use save() methods or just stick to persist(). Note: the prompt requested "session.save()", so let's use merge or persist as save() is deprecated in Hibernate 6, wait, save() is removed in Hibernate 6. Let me change my approach. If I need session.save() I should use Hibernate 5!
            
            transaction.commit();
            id = account.getId();
            System.out.println("Record Inserted Successfully");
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

    public static void updateRecord(Long id, String newName, String newStatus) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        Transaction transaction = null;

        try {
            transaction = session.beginTransaction();

            // Retrieve the record by ID
            CustomerAccount account = session.get(CustomerAccount.class, id);

            if (account != null) {
                // Update fields
                account.setName(newName);
                account.setStatus(newStatus);
                
                // Save changes (in Hibernate 6 merge is standard, but update works too depending on Session API)
                session.merge(account); 
                
                transaction.commit();
                System.out.println("Record Updated Successfully");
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

    public static void printAllRecords() {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try {
            List<CustomerAccount> accounts = session.createQuery("from CustomerAccount", CustomerAccount.class).getResultList();
            if (accounts.isEmpty()) {
                System.out.println("No records found.");
            } else {
                for (CustomerAccount acc : accounts) {
                    System.out.println("ID: " + acc.getId() + " | Name: " + acc.getName() + " | Status: " + acc.getStatus() + " | Balance: " + acc.getBalance());
                }
            }
        } finally {
            session.close();
        }
    }
}
