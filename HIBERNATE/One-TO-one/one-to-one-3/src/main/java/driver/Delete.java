package driver;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import entity.Engine;

public class Delete {

	public static void main(String[] args) {
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("bhuvan");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction transaction = entityManager.getTransaction();
		
//		Car car = entityManager.find(Car.class, 3);
		
		Engine engine = entityManager.find(Engine.class, 105);
		
		transaction.begin();
		entityManager.remove(engine);
		transaction.commit();
	}
}
