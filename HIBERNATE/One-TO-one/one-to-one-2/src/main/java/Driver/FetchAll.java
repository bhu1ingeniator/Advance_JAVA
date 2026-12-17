package Driver;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import Entity.Adhar;
import Entity.Person;

public class FetchAll {

public static void main(String[] args) {
		
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("bhuvan");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction transaction = entityManager.getTransaction();
		
		List<Person> resultList = entityManager.createQuery("select p from Person p",Person.class).getResultList();
		
		if (resultList.isEmpty()) {
			System.out.println("Person Details Not Found");
			
		}else {
        for (Person person : resultList) {
				
				System.out.println("Person ID: "+person.getPid());
				System.out.println("Person Name: "+person.getName());
				System.out.println("Person Address: "+person.getAddress());
				System.out.println("Person Age: "+person.getAge());
				System.out.println("-------------");
				
				Adhar adhar = person.getAdhar();
				
				System.out.println("Aadhar ID: "+adhar.getAid());
				System.out.println("Aadhar Number: "+adhar.getAnumber());
				System.out.println("************");
		}
		}
}
}
