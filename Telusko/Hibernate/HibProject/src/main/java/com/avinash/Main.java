package com.avinash;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.lang.reflect.Array;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        Laptop l1 = new Laptop();
        l1.setLid(1);
        l1.setBrand("Asus");
        l1.setModel("Notebook");
        l1.setRam(16);


        Laptop l2 = new Laptop();
        l2.setLid(2);
        l2.setBrand("Lenovo");
        l2.setModel("ThinkPad");
        l2.setRam(12);

        Laptop l3 = new Laptop();
        l3.setLid(3);
        l3.setBrand("Apple");
        l3.setModel("MackBook");
        l3.setRam(8);

        Alien a1 = new Alien();
        a1.setAid(1);
        a1.setAname("Alen");
        a1.setTech("Java");
        a1.setLaptops(Arrays.asList(l1,l2));

        Alien a2 = new Alien();
        a2.setAid(2);
        a2.setAname("Blake");
        a2.setTech("Python");
        a2.setLaptops(Arrays.asList(l1,l3));



        a1.setLaptops(Arrays.asList(l1, l2));
        a2.setLaptops(Arrays.asList(l3));




        SessionFactory sf = new Configuration()
                .addAnnotatedClass(com.avinash.Alien.class)
                .addAnnotatedClass(com.avinash.Laptop.class)
                .configure()
                .buildSessionFactory();//cfg.buildSessionFactory();

        Session session = sf.openSession();

        Transaction tx = session.beginTransaction();

        session.persist(l1);
        session.persist(l2);
        session.persist(l3);
        session.persist(a1);
        session.persist(a2);

        tx.commit();


        session.close();

        Session session1 = sf.openSession();
        Alien a3 = session1.find(Alien.class, 1);
        System.out.println(a3);
        session1.close();


        sf.close();

//        System.out.println(a1);
    }
}