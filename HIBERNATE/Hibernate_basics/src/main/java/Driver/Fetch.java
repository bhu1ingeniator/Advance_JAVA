package Driver;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import Entity.Student;

public class Fetch {
	public static void main(String[] args) {
		
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("bhuvan");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		
		Student std = entityManager.find(Student.class, 101);
		
	    System.out.println(std.getId());
	    System.out.println(std.getName());
	    System.out.println(std.getAge());
	}

}
