package Driver;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import Entity.Car;
import Entity.Engine;

public class Update {

	public static void main(String[] args) {
		
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("bhuvan");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction transaction = entityManager.getTransaction();
		
		Car car = entityManager.find(Car.class, 5);
		
		if(car!=null) {
			transaction.begin();
			
			car.setCar_color("Dark_Blue");
			
			Engine engine = car.getEngine();
			if(engine!=null) {
				engine.setCc(50000);
			}
			transaction.commit();
			System.out.println("Car Details updated sucessfully");
		}else {
			System.out.println("Car Details not found");
		}
	}
}
