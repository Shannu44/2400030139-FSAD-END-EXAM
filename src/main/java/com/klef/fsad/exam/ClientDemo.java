package com.klef.fsad.exam;

import java.time.LocalDate;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ClientDemo {

    public static void main(String[] args) {
        try (SessionFactory factory = new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
             Scanner scanner = new Scanner(System.in)) {

            while (true) {
                System.out.println("\n===== Department Operations =====");
                System.out.println("1. Insert Department");
                System.out.println("2. Delete Department by ID");
                System.out.println("3. Exit");
                System.out.print("Enter your choice: ");

                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {
                    case 1 -> insertDepartment(factory, scanner);
                    case 2 -> deleteDepartmentById(factory, scanner);
                    case 3 -> {
                        System.out.println("Application closed.");
                        return;
                    }
                    default -> System.out.println("Invalid choice.");
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void insertDepartment(SessionFactory factory, Scanner scanner) {
        System.out.print("Enter department name: ");
        String name = scanner.nextLine();

        System.out.print("Enter description: ");
        String description = scanner.nextLine();

        System.out.print("Enter date (yyyy-mm-dd): ");
        LocalDate date = LocalDate.parse(scanner.nextLine());

        System.out.print("Enter status: ");
        String status = scanner.nextLine();

        System.out.print("Enter location: ");
        String location = scanner.nextLine();

        System.out.print("Enter HOD name: ");
        String hodName = scanner.nextLine();

        Department department = new Department(name, description, date, status, location, hodName);
        Transaction transaction = null;

        try (Session session = factory.openSession()) {
            transaction = session.beginTransaction();
            session.persist(department);
            transaction.commit();
            System.out.println("Department inserted successfully with ID: " + department.getId());
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    private static void deleteDepartmentById(SessionFactory factory, Scanner scanner) {
        System.out.print("Enter department ID to delete: ");
        int id = Integer.parseInt(scanner.nextLine());
        Transaction transaction = null;

        try (Session session = factory.openSession()) {
            transaction = session.beginTransaction();
            Department department = session.get(Department.class, id);

            if (department == null) {
                System.out.println("Department not found with ID: " + id);
            } else {
                session.remove(department);
                System.out.println("Department deleted successfully.");
            }

            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }
}
