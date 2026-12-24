package com.avinash;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.setsAge(3);
        s1.setRollNo(2);
        s1.setsName("Aadyansha");

        System.out.println(s1);


        SessionFactory sf = new Configuration()
                .addAnnotatedClass(com.avinash.Student.class)
                .configure()
                .buildSessionFactory();//cfg.buildSessionFactory();

        Session session = sf.openSession();

        Transaction transaction = session.beginTransaction();
        session.persist(s1);

        transaction.commit();
        session.close();
        sf.close();
    }
}