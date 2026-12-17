package Driver;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import Entity.Student;

public class Update {

	public static void main(String[] args) {
		
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("bhuvan");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction transaction = entityManager.getTransaction();
		
		Student std = entityManager.find(Student.class, 102);
		std.setName("prajwal");
		std.setAge(25);
		
		transaction.begin();
		entityManager.merge(std);
		transaction.commit();
	}
}
