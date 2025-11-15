package com.telusko;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

//OneToOne mapping Relationship Lecture 13

public class Main {
    public static void main(String[] args) {

        Laptop l1 = new Laptop();
        l1.setLid(8);
        l1.setBrand("Hp");
        l1.setModel("Victusxs");
        l1.setRam(16);


        Alien a1 = new Alien();
        a1.setAid(108);
        a1.setAname("Navin Ray");
        a1.setTech("Java");
        a1.setLaptop(l1);

        SessionFactory sf = new Configuration()
                .configure()
                .addAnnotatedClass(com.telusko.Alien.class)
                .addAnnotatedClass(com.telusko.Laptop.class)
                .buildSessionFactory();

        Session session = sf.openSession();

        Transaction transaction = session.beginTransaction();
        session.persist(l1);
        session.persist(a1);
        transaction.commit();

        Alien a2 = session.find(Alien.class, 108);
        System.out.println(a2);
        session.close();
        sf.close();


    }

}