package com.avinash;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {
        Alien a1 = new Alien();
        a1.setAid(1);
        a1.setAname("Alen");
        a1.setTech("Java");



        SessionFactory sf = new Configuration()
                .addAnnotatedClass(com.avinash.Alien.class)
                .configure()
                .buildSessionFactory();//cfg.buildSessionFactory();

        Session session = sf.openSession();

        //a1 = session.find(Alien.class, 2);

        Transaction tx = session.beginTransaction();

        session.persist(a1);

        tx.commit();


        session.close();
        sf.close();

        System.out.println(a1);
    }
}