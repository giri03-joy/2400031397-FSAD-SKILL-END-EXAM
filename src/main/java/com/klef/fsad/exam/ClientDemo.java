package com.klef.fsad.exam;

import java.util.Date;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class ClientDemo {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();
        Transaction tx = null;

        Scanner sc = new Scanner(System.in);

        System.out.println("1. Insert Department");
        System.out.println("2. View Department by ID");
        System.out.print("Enter choice: ");
        int choice = sc.nextInt();

        if (choice == 1) {

            try {
                tx = session.beginTransaction();

                Department d = new Department();
                d.setName("CSE");
                d.setDescription("Computer Science Department");
                d.setDate(new Date());
                d.setStatus("ACTIVE");

                ((Object) session).save(d);

                tx.commit();

                System.out.println("Department Inserted Successfully!");

            } catch (Exception e) {
                if (tx != null) tx.rollback();
                e.printStackTrace();
            }

        } else if (choice == 2) {

            System.out.print("Enter Department ID: ");
            int id = sc.nextInt();

            Department d = session.get(Department.class, id);

            if (d != null) {
                System.out.println("ID: " + d.getId());
                System.out.println("Name: " + d.getName());
                System.out.println("Description: " + d.getDescription());
                System.out.println("Date: " + d.getDate());
                System.out.println("Status: " + d.getStatus());
            } else {
                System.out.println("Department not found!");
            }
        }

        session.close();
        factory.close();
        sc.close();
    }
}