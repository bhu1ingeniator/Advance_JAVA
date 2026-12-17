package Driver;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import Entity.Car;
import Entity.Engine;

public class Delete {

public static void main(String[] args) {
		
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("bhuvan");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction transaction = entityManager.getTransaction();
		
		Car car = entityManager.find(Car.class, 2);
		
		if(car!=null) {
			transaction.begin();
			
			entityManager.remove(car);
			
			Engine engine = car.getEngine();
			if(engine!=null) {
				entityManager.remove(engine);
			}
			transaction.commit();
			System.out.println("Car details deleted");
		}else {
			System.out.println("Car details found not");
		}
		}
}