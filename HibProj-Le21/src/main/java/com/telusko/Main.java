package com.telusko;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

// Understand the difference between get() and load() in Hibernate Lecture 21

public class Main {
    public static void main(String[] args) {


        SessionFactory sf = new Configuration()
                .configure()
                .addAnnotatedClass(com.telusko.Laptop.class)
                .buildSessionFactory();

        Session session = sf.openSession();

      //  Laptop laptop = session.find(Laptop.class, 2); //find = get
//      Laptop laptop = session.getReference(Laptop.class, 2); // getReference = Load

        Laptop laptop = session.getReference(Laptop.class,2);
        System.out.println(laptop);
        session.close();

        sf.close();


    }

}
/*
    | Method           | When Data Loads | If Row Missing                   | Object Type  |
        | ---------------- | --------------- | -------------------------------- | ------------ |
        | `find()`         | Immediately     | returns `null`                   | Real object  |
        | `getReference()` | When accessed   | throws `EntityNotFoundException` | Proxy object |
*/