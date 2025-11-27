package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
//import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import org.example.entity.Employee;

/**
 * @author jalibkenz
 * Use Case
 *
 * remove @Cacheable in line 5 of Employee.java (model) and then L2 cache will not be used
 * L1 cache is automatic(as it is within the same manager)
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hibernate L1 L2 Example" );

        EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("myPersistenceUnit1");
        EntityManager entityManager = entityManagerFactory.createEntityManager();
//        EntityTransaction transaction = entityManager.getTransaction();
//        transaction.begin();

        //create Employee
//        Employee employee=new Employee("Kenz");
//        entityManager.persist(employee);

        //commit transaction
//        transaction.commit();

        //finding Jalib
        //QUERY 1
        Employee employee1 = entityManager.find(Employee.class, 1);
        System.out.println(employee1);

        //QUERY 2 (Printing from L1 Cache) // No need to run again the query
        System.out.println(entityManager.find(Employee.class, 1));

        //closing manager
        //closing factory

//        //L1 CACHE ||
//        entityManager.close();
//        entityManagerFactory.close();

        //L2 CACHE
        entityManager.close();



        //MANAGER is CLOSED  | ONLY FACTORY OPEN
        //QUERY 3 L1 cache is not shared with another manager, so creating another manager

        EntityManager entityManager55 = entityManagerFactory.createEntityManager();
        System.out.println(entityManager55.find(Employee.class, 1));

        entityManagerFactory.close();



    }
}
