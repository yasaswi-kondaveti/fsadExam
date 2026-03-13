package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;
import java.util.Scanner;

public class ClientDemo
{
 public static void main(String[] args)
 {

  Configuration cfg = new Configuration();
  cfg.configure("hibernate.cfg.xml");

  SessionFactory sf = cfg.buildSessionFactory();
  Session session = sf.openSession();

  Scanner sc = new Scanner(System.in);

  System.out.println("1. Insert Record");
  System.out.println("2. View Record by ID");

  int choice = sc.nextInt();

  if(choice == 1)
  {
   Transaction tx = session.beginTransaction();

   Hospital h = new Hospital();

   System.out.println("Enter Hospital Name:");
   sc.nextLine();
   h.setName(sc.nextLine());

   System.out.println("Enter Description:");
   h.setDescription(sc.nextLine());

   h.setDate(new Date());

   System.out.println("Enter Status:");
   h.setStatus(sc.nextLine());

   session.save(h);

   tx.commit();

   System.out.println("Record Inserted Successfully");
  }

  else if(choice == 2)
  {
   System.out.println("Enter ID:");
   int id = sc.nextInt();

   Hospital h = session.get(Hospital.class, id);

   if(h != null)
   {
    System.out.println("ID : " + h.getId());
    System.out.println("Name : " + h.getName());
    System.out.println("Description : " + h.getDescription());
    System.out.println("Date : " + h.getDate());
    System.out.println("Status : " + h.getStatus());
   }
   else
   {
    System.out.println("Record Not Found");
   }
  }

  session.close();
  sf.close();
 }

}