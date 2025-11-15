package com.telusko;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Arrays;

// OneToMany and ManyToOne Relationship mapping theory Lecture 14
public class Main {
    public static void main(String[] args) {

        Laptop l1 = new Laptop();
        l1.setLid(3);
        l1.setBrand("Apple");
        l1.setModel("MacAir");
        l1.setRam(16);


        Laptop l2 = new Laptop();
        l2.setLid(4);
        l2.setBrand("HP");
        l2.setModel("XPS");
        l2.setRam(32);

        Alien a1 = new Alien();
        a1.setAid(102);
        a1.setAname("Ritesh");
        a1.setTech("Java");
        a1.setLaptops(Arrays.asList(l1, l2));

        l1.setAlien(a1);
        l2.setAlien(a1);

        SessionFactory sf = new Configuration()
                .configure()
                .addAnnotatedClass(com.telusko.Alien.class)
                .addAnnotatedClass(com.telusko.Laptop.class)
                .buildSessionFactory();

        Session session = sf.openSession();

        Transaction transaction = session.beginTransaction();
        session.persist(l1);
        session.persist(l2);
        session.persist(a1);
        transaction.commit();

        Alien a2 = session.find(Alien.class, 102);
        System.out.println(a2);
        session.close();
        sf.close();


    }

}