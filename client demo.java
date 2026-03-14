package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import java.util.Date;

public class ClientDemo
{

 public static void main(String[] args)
 {

  Configuration cfg = new Configuration();
  cfg.configure("hibernate.cfg.xml");

  SessionFactory factory = cfg.buildSessionFactory();
  Session session = factory.openSession();

  Transaction tx = session.beginTransaction();

  // INSERT RECORD

  Movie m = new Movie();

  m.setName("RRR");
  m.setReleasedate(new Date());
  m.setStatus("Released");
  m.setRating(9.5);

  session.save(m);

  System.out.println("Movie Inserted Successfully");

  tx.commit();

  // UPDATE USING HQL

  session = factory.openSession();
  tx = session.beginTransaction();

  String hql = "update Movie set name=?1, status=?2 where id=?3";

  Query q = session.createQuery(hql);

  q.setParameter(1,"RRR Updated");
  q.setParameter(2,"Blockbuster");
  q.setParameter(3,1);

  int result = q.executeUpdate();

  System.out.println(result + " Record Updated");

  tx.commit();

  session.close();
  factory.close();
 }
}6