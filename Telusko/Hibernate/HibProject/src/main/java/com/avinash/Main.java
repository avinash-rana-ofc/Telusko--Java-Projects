package com.avinash;

import jakarta.persistence.Query;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        SessionFactory sf = new Configuration()
                .addAnnotatedClass(com.avinash.Alien.class)
                .addAnnotatedClass(com.avinash.Laptop.class)
                .configure()
                .buildSessionFactory();//cfg.buildSessionFactory();

        Session session = sf.openSession();

//        select * from laptop where ram = 16; SQL
//        from laptop where ram = 16; HQL

        Query query = session.createQuery("FROM Laptop WHERE ram = 16");
        List<Laptop> laptopList = query.getResultList();
        //Laptop l1 = session.find(Laptop.class, 1);

        System.out.println(laptopList);
        session.close();

        sf.close();

//        System.out.println(a1);
    }
}