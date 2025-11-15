package com.telusko;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;


// Update and delete objects Lecture 9

public class Main {
    public static void main(String[] args) {

      //  Student s1 = new Student();


//        s1.setRollNo(103);
//        s1.setsName("Harsh");
//        s1.setsAge(23);

//        s1.setRollNo(109);
//        s1.setsName("Anvit");
//        s1.setsAge(29);

        SessionFactory sf = new Configuration()
                .configure()
                .addAnnotatedClass(com.telusko.Student.class)
                .buildSessionFactory();

        Session session = sf.openSession();

        Student s1 = session.find(Student.class, 106);

        // Step 4: Begin transaction
        Transaction transaction = session.beginTransaction();

        if (s1 != null) {
            // Modify the object (Hibernate tracks it automatically)
            s1.setsName("Anvit Sharma");
            s1.setsAge(31);

            System.out.println("✅ Student details updated successfully!");
        } else {
            System.out.println("❌ Student not found!");
        }

        // Commit transaction → Hibernate auto-generates SQL UPDATE
        transaction.commit();

        // Close session and factory
        session.close();
        sf.close();

        // Step 9: Print updated object
        System.out.println(s1);

       /* This code used for delete objects of students

       s1 = session.find(Student.class, 109);
        Transaction transaction = session.beginTransaction();
        session.remove(s1);
        transaction.commit();
        session.close();
        sf.close();
        System.out.println(s1); */

    }

}