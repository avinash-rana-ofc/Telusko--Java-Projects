package com.avinash;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.setsAge(31);
        s1.setRollNo(1);
        s1.setsName("Debaleena");

        System.out.println(s1);


        Configuration cfg = new Configuration();
        cfg.addAnnotatedClass(com.avinash.Student.class);
        cfg.configure();
        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        Transaction transaction = session.beginTransaction();
        session.persist(s1);
        transaction.commit();
    }
}