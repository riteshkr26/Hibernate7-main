package com.telusko;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

//Refactoring and fetch the data Lecture 8

public class Main {
    public static void main(String[] args) {

        Student s1 = new Student();


        s1.setRollNo(109);
        s1.setsName("Ritesh");
        s1.setsAge(21);

        Student s2 = null;

        SessionFactory sf = new Configuration()
                .configure()
                .addAnnotatedClass(com.telusko.Student.class)
                .buildSessionFactory();

        Session session = sf.openSession();
        s2 = session.find(Student.class, 109);

        session.close();
        sf.close();
        System.out.println(s2);

    }

}