package driver;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import entity.Car;
import entity.Engine;

public class Update {

	public static void main(String[] args) {
		
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("bhuvan");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction transaction = entityManager.getTransaction();
		
//		Engine eng = entityManager.find(Engine.class, 105);
//		eng.setCc(3000);
//		eng.setType("diseal");
		
		Car car = entityManager.find(Car.class, 2);
		car.setEngine(105);
		
		transaction.begin();
		entityManager.merge(car);
		transaction.commit();
	}
}
