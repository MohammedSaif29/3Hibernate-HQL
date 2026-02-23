package com.klu.hibernateHQLDemo1;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class App {

    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();
        session.beginTransaction();

        // HQL query (EXP-3)
        Query<String> query = session.createQuery(
                "select studentName from Student where marks > 70",
                String.class
        );

        List<String> studentList = query.list();

        for (String name : studentList) {
            System.out.println("Student Name: " + name);
        }

        session.getTransaction().commit();
        session.close();
        factory.close();
    }
}