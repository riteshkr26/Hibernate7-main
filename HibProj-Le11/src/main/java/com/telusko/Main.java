package com.telusko;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

//Embeddable Lecture 11  @Embeddable = class shares the same table with the main entity.


public class Main {
    public static void main(String[] args) {

        Laptop l1 = new Laptop();
        l1.setBrand("HP");
        l1.setModel("Victus");
        l1.setRam(16);


        Alien a1 = new Alien();
        a1.setAid(105);
        a1.setAname("Ritesh");
        a1.setTech("Java");
        a1.setLaptop(l1);

        SessionFactory sf = new Configuration()
                .configure()
                .addAnnotatedClass(com.telusko.Alien.class)
                .buildSessionFactory();

        Session session = sf.openSession();

        Transaction transaction = session.beginTransaction();
        session.persist(a1);
        transaction.commit();

        Alien a2 = session.find(Alien.class, 105);
        System.out.println(a2);
        session.close();
        sf.close();


    }

}