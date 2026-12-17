package Driver;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import Entity.Car;
import Entity.Engine;

public class Insert {

	public static void main(String[] args) {
		
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("bhuvan");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction transaction = entityManager.getTransaction();
		
//		Car c1 = new Car(1,"toyoto_Velfier","lightBlack");
		Car c2 = new Car(2,"Polo_gt","Matte");
		Car c3 = new Car(3,"G-Wagon","Green");
		Car c4 = new Car(4,"Dodge_Challenger","Red");
		Car c5 = new Car(5,"Mustang","Blue");
		Car c6 = new Car(6,"Lamborgini_Urus","yellow");
		Car c7 = new Car(7,"Rolls_Royce","Brown");
		
		
		
//		Engine e1 = new Engine(1,"petrol",1999);
		Engine e2 = new Engine(2,"Diesel/petrol",2356);
		Engine e3 = new Engine(3,"petrol",3000);
		Engine e4 = new Engine(4,"Diesel",1995);
		Engine e5 = new Engine(5,"petrol",2988);
		Engine e6 = new Engine(6,"petrol",5888);
		Engine e7 = new Engine(7,"Diesel",1100);
		
//		c1.setEngine(e1);
//		transaction.begin();
		
		c2.setEngine(e2);
		
		
		c3.setEngine(e3);
		
		
		c4.setEngine(e4);
		
		c5.setEngine(e5);
		
		c6.setEngine(e6);
		
		c7.setEngine(e7);
		transaction.begin();
		
//		entityManager.persist(e1);
//		entityManager.persist(c1);
		
		entityManager.persist(e2);
		entityManager.persist(c2);
		
		entityManager.persist(e3);
		entityManager.persist(c3);
		
		entityManager.persist(e4);
		entityManager.persist(c4);
		
		entityManager.persist(e5);
		entityManager.persist(c5);
		
		entityManager.persist(e6);
		entityManager.persist(c6);
		
		entityManager.persist(e7);
		entityManager.persist(c7);
		
		System.out.println("car details inserted successfully");
		
		transaction.commit();
		
		
		
		
	}
}
