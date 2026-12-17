package driver;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import entity.Car;
import entity.Engine;

public class Insert {
	
	public static void main(String[] args) {
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("bhuvan");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction transaction = entityManager.getTransaction();
		
		Car c = new Car(4,"rolls-royce",2500000);
		Engine e = new Engine(103,"petrol",1000);
		c.setEngine(e);
		
//		transaction.begin();
//		entityManager.persist(e);
//		transaction.commit();
		
		transaction.begin();
		entityManager.persist(c);
		transaction.commit();
	}

}
