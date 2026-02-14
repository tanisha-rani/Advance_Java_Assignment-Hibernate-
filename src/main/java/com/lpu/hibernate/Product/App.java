package com.lpu.hibernate.Product;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
        Configuration config= new Configuration();
        config.configure();
        SessionFactory sessionfactory = config.buildSessionFactory();
        
        
        Session session= sessionfactory.openSession();
        
        Transaction tx= session.beginTransaction();
        
        
        //Create operation
        Product p1= new Product(111111000, "Shampoo","Best for hairfall", "HairCare",10,199.0,"SMP102" ,true);
        session.save(p1);
        
        Product p2= new Product(111111001, "FaceWash","Best for dry skin", "Health nad hygine",100,159.0,"FCH102" ,false);
        session.save(p2);
        
        
        //read operation
        Product fetchedProduct = session.get(Product.class, 111111000);

        if (fetchedProduct != null) {
            System.out.println("Product Found:");
            System.out.println(fetchedProduct);
        }
        
        
        //update operation
        
        Product productToUpdate= session.get(Product.class, 111111001);
        productToUpdate.setCategory("Health and hygiene");
        productToUpdate.setQuantity(20);
        
       session.update(productToUpdate);
       tx.commit();
        
       Transaction tx1= session.beginTransaction();

        //Delete operation
        Product deleteProduct= session.get(Product.class, 111111001);
        session.delete(deleteProduct);
        System.out.println("deleted successfully!!");
        
        tx1.commit();
        session.close();
        sessionfactory.close();
    }
}
