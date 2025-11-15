package com.telusko;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

//Changing Table and Column names Lecture 10

public class Main {
    public static void main(String[] args) {

        Alien a1 = new Alien();
        a1.setAid(110);
        a1.setAname("Harsh sharma");
        a1.setTech("Java");

        SessionFactory sf = new Configuration()
                .configure()
                .addAnnotatedClass(com.telusko.Alien.class)
                .buildSessionFactory();

        Session session = sf.openSession();

        Transaction transaction = session.beginTransaction();
        session.persist(a1);
        transaction.commit();
        session.close();
        sf.close();


    }

}