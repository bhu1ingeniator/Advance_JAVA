package Driver;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import Entity.Student;

public class FetchById {

	public static void main(String[] args) {
		
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("bhuvan");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction transaction = entityManager.getTransaction();
		
		transaction.begin();
		
		Student std = entityManager.find(Student.class, 106);
		
		if(std!=null) {
			System.out.println("ID: "+std.getId());
			System.out.println("Name: "+std.getName());
			System.out.println("Age: "+std.getAge());
			System.out.println("Address "+std.getAddress());
		}else {
			System.out.println("student data unavailable!");
		}
		
		transaction.commit();
	}
}
