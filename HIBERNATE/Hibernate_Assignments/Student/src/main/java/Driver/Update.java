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
		
		transaction.begin();
		
		Student std = entityManager.find(Student.class, 101);
		
		if(std!=null) {
			std.setName("virat");
			std.setAge(34);
			std.setAddress("Delhi");
		}else {
			System.out.println("student Data not found $");
		}
		
		transaction.commit();
	}
}
