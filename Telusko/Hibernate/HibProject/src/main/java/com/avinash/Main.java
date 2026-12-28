package com.avinash;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student();
        s1.setsAge(0);
        s1.setRollNo(2);
        s1.setsName("Aadyansha");

        System.out.println(s1);


        SessionFactory sf = new Configuration()
                .addAnnotatedClass(com.avinash.Student.class)
                .configure()
                .buildSessionFactory();//cfg.buildSessionFactory();

        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        session.merge(s1);

        tx.commit();


        session.close();
        sf.close();

        System.out.println(s1);
    }
}