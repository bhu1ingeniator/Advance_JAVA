package Driver;

import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;

import Entity.Student;

public class Fetchall {

	public static void main(String[] args) {
		
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("bhuvan");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		
		Query query = entityManager.createQuery("select s from Student s");
		List<Student> list = query.getResultList();
		
		for (Student student : list) {
		  System.out.println(student.getId());
		  System.out.println(student.getName());
		  System.out.println(student.getAge());
		  
		  System.out.println("-----------------------------------------");
		}
	}
}
