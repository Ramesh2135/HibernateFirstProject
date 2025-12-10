package HibernateProject.FirstProj;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import java.util.Scanner;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
    	
    	Scanner scan = new Scanner(System.in);
    	System.out.println("Enter the name,marks,email");
    	
    	Student s1 = new Student(scan.next(),scan.nextInt(),scan.next());
    	
    	
    	//Step 1 : load the configuration
    	 Configuration configuration = new Configuration();
    	 configuration.configure("hibernate.cfg.xml");
    
    	 
    	 //Step 2 : create session factory
   SessionFactory factory 	 = configuration.buildSessionFactory();
   
   
  //Step 3 : open Session
   Session session = factory.openSession();
   
   //Step 4 : Begin Transaction
   Transaction transaction = session.beginTransaction();
   
   
   //Step 5 : Perform Operation
   session.persist(s1);
   
   //Step 6 : Commit Transaction
   transaction.commit();
   
   //Step 7 : Close Session and SessionFactory
   session.close();
   
   factory.close();
    }
}
