package Driver;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import Entity.Adhar;
import Entity.Person;

public class FetchById {

public static void main(String[] args) {
		
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("bhuvan");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction transaction = entityManager.getTransaction();
		
		Person person = entityManager.find(Person.class, 3);
		
		if (person!=null) {
			System.out.println("Person ID: "+person.getPid());
			System.out.println("Person Name: "+person.getName());
			System.out.println("Person Address: "+person.getAddress());
			System.out.println("Person Age: "+person.getAge());
			
			Adhar adhar = person.getAdhar();  
			
			System.out.println("Aadhar ID: "+adhar.getAid());
			System.out.println("Aadhar Number: "+adhar.getAnumber());
		}else {
			System.out.println("Person Details Not Found");
		}
}
			
}
