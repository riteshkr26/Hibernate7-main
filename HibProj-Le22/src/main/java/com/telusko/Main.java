package com.telusko;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

// Hibernate Level 2 Cache with Ehcache Lecture 22

public class Main {
    public static void main(String[] args) {


        SessionFactory sf = new Configuration()
                .configure()
                .addAnnotatedClass(com.telusko.Laptop.class)
                .buildSessionFactory();

       // Session session = sf.openSession();

        // Used for level 1 cache
      /*  Laptop l1 = session.find(Laptop.class, 2); // DB query runs
        System.out.println(l1);
        Laptop l2 = session.find(Laptop.class, 2); // No DB query, fetched from first-level cache

        session.close(); */

        // Used for Level 2 cache
        Session session1 = sf.openSession();
        Laptop l3 = session1.find(Laptop.class, 2); // DB query hits again when level 1 cache occurs
       System.out.println(l3);
        session1.close();

        Session session2 = sf.openSession();
        Laptop l4 = session2.find(Laptop.class, 2); // Gets from second-level cache if enabled
        System.out.println(l4);
        session2.close();


        sf.close();


    }

}
/*
        | Feature                   | First-Level Cache          | Second-Level Cache              |
        | ------------------------- | -------------------------- | ------------------------------- |
        | **Scope**                 | One session                | Across sessions                 |
        | **Default**               | ✅ Yes                      | ❌ No                            |
        | **DB hit (same session)** | ❌ No                       | ❌ No if cached                  |
        | **DB hit (new session)**  | ✅ Yes                      | ❌ No if cached                  |
        | **Config needed**         | None                       | `@Cache` + provider setup       |
        | **Purpose**               | Reduce DB calls in session | Reduce DB calls across sessions |
*/