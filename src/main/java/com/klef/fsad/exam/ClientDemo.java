package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo {
    public static void main(String[] args) {

        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");

        // ⭐ force register entity
        cfg.addAnnotatedClass(Restaurant.class);

        SessionFactory sf = cfg.buildSessionFactory();
        Session s = sf.openSession();
        Transaction tx = s.beginTransaction();

        Restaurant r = new Restaurant();
        r.setName("ABC");
        r.setStatus("Open");
        r.setDate(new Date());

        s.save(r);

        tx.commit();
        s.close();

        System.out.println("DONE");
    }
}