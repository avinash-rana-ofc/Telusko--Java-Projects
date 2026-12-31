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

        Query query = session.createQuery("SELECT model, brand FROM Laptop WHERE ram = ?1");
        query.setParameter(1, 8);
        List<Object []> laptopList = query.getResultList();
        //Laptop l1 = session.find(Laptop.class, 1);

        for(Object[] data : laptopList){
            System.out.println(data[0] + " " + data[1]);
        }
        session.close();

        sf.close();

//        System.out.println(a1);
    }
}