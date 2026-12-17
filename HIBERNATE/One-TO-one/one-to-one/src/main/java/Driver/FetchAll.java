package Driver;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import Entity.Car;
import Entity.Engine;

public class FetchAll {

public static void main(String[] args) {
		
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("bhuvan");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction transaction = entityManager.getTransaction();
		
		List<Car> resultList = entityManager.createQuery("select c from Car c",Car.class).getResultList();
		
		if (resultList.isEmpty()) {
			System.out.println("Car Not Found");
			
		}else {
			
			for(Car car : resultList){
				System.out.println("Car Id: "+car.getId());
				System.out.println("Car Name: "+car.getCar_Name());
				System.out.println("Car Color: "+car.getCar_color());
				System.out.println("----------");
				
				Engine engine = car.getEngine();
				
				System.out.println("Engine Id: "+engine.getId());
				System.out.println("Varient: "+engine.getEngineVarient());
				System.out.println("Cc: "+engine.getCc());
				
				System.out.println("*************");
				
				
		
			}
		}
		}
}
