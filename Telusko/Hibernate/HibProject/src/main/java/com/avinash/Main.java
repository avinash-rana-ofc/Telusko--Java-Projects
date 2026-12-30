package com.avinash;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class Main {
    public static void main(String[] args) {
        Laptop l1 = new Laptop();
        l1.setLid(1);
        l1.setBrand("Asus");
        l1.setModel("Notebook");
        l1.setRam(16);

        Alien a1 = new Alien();
        a1.setAid(1);
        a1.setAname("Alen");
        a1.setTech("Java");
        a1.setLaptop(l1);



        SessionFactory sf = new Configuration()
                .addAnnotatedClass(com.avinash.Alien.class)
                .addAnnotatedClass(com.avinash.Laptop.class)
                .configure()
                .buildSessionFactory();//cfg.buildSessionFactory();

        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        session.persist(l1);
        session.persist(a1);

        tx.commit();


        session.close();
        sf.close();

        System.out.println(a1);
    }
}