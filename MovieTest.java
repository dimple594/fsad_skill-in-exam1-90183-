package com.klef.fsad.exam;

import static org.junit.Assert.assertNotNull;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.junit.Test;

public class MovieTest 
{

    @Test
    public void testHibernateConnection() 
    {
        Configuration cfg = new Configuration();
        cfg.configure();

        SessionFactory factory = cfg.buildSessionFactory();
        Session session = factory.openSession();

        assertNotNull(session);

        session.close();
        factory.close();
    }
}