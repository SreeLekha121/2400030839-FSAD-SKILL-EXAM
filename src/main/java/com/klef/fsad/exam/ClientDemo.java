package com.klef.fsad.exam;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo
{
    public static void main(String[] args)
    {
        Configuration cfg=new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Transport.class);

        SessionFactory sf=cfg.buildSessionFactory();
        Session session=sf.openSession();

        Transaction tx=session.beginTransaction();

        Transport t1=new Transport(1,"Sree Travels","10-03-2026","Available");
        Transport t2=new Transport(2,"Orange Bus","11-03-2026","Booked");
        Transport t3=new Transport(3,"VRL Logistics","12-03-2026","Running");

        session.persist(t1);
        session.persist(t2);
        session.persist(t3);

        tx.commit();

        System.out.println("Records Inserted Successfully");

        // HQL Query
        Query<Transport> query=session.createQuery("from Transport",Transport.class);

        List<Transport> list=query.list();

        System.out.println("Transport Records");

        for(Transport t:list)
        {
            System.out.println(t);
        }

        session.close();
        sf.close();
    }
}