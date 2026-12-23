package com.Kodnest.DepartmentHibernate;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class App {

    public static void main(String[] args) {
        // Scanner to read department details from the console
        Scanner scanner = new Scanner(System.in);

        // Declare Hibernate resources outside try so they can be closed in finally
        SessionFactory sessionFactory = null;
        Session session = null;
        Transaction transaction = null;
        boolean saved = false;

        try {
            // Read user input (DepID is not requested because MySQL generates it automatically)
            System.out.println("Enter Department Name:");
            String depName = scanner.nextLine();

            System.out.println();
            System.out.println("Enter Department Location:");
            String depLocation = scanner.nextLine();

            System.out.println();
            System.out.println("Enter Number of Employees:");
            int numOfEmployees = scanner.nextInt();

            System.out.println();
            System.out.println("Enter Number of Branches:");
            int numOfBranches = scanner.nextInt();

            // Step 1: Load Hibernate configuration from src/main/resources/hibernate.cfg.xml
            Configuration configuration = new Configuration();
            configuration.configure("hibernate.cfg.xml");

            // Step 2: Build the SessionFactory from the configuration
            sessionFactory = configuration.buildSessionFactory();

            // Step 3: Open a new Session (represents a connection/unit of work with the database)
            session = sessionFactory.openSession();

            // Step 4: Begin a database transaction
            transaction = session.beginTransaction();

            // Step 5: Create a Department object using the values entered by the user
            Department department = new Department(depName, depLocation, numOfEmployees, numOfBranches);

            // Step 6: Save the Department object to the database using session.persist()
            session.persist(department);

            // Step 7: Commit the transaction to permanently save the record in MySQL
            transaction.commit();
            saved = true;
        } catch (Exception e) {
            // Roll back the transaction if an error occurred while it was active
            if (transaction != null && transaction.isActive()) {
                transaction.rollback();
                System.err.println("Transaction rolled back due to an error.");
            }
            System.err.println("Failed to save department: " + e.getMessage());
            e.printStackTrace();
        } finally {
            // Step 8: Close all Hibernate and input resources
            if (session != null) {
                session.close();
            }
            if (sessionFactory != null) {
                sessionFactory.close();
            }
            scanner.close();
        }

        // Step 9: Print success message after saving and closing resources
        if (saved) {
            System.out.println();
            System.out.println("Department saved successfully!");
        }
    }
}
