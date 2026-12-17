package Driver;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import Entity.Car;
import Entity.Engine;

public class FetchById {

	
public static void main(String[] args) {
		
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("bhuvan");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction transaction = entityManager.getTransaction();
		
		Car car = entityManager.find(Car.class, 1);
		
		if (car!=null) {
			System.out.println("Car Id: "+car.getId());
			System.out.println("Car Name: "+car.getCar_Name());
			System.out.println("Car Color: "+car.getCar_color());
			
			Engine engine = car.getEngine();
			
			System.out.println("Engine Id: "+engine.getId());
			System.out.println("Varient: "+engine.getEngineVarient());
			System.out.println("Cc: "+engine.getCc());
			
			
		}else {
			System.out.println("Car Details Not Found");
		}
	}
}
