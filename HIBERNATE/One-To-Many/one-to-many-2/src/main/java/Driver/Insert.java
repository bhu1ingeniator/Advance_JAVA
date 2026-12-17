package Driver;

import java.util.ArrayList;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import Entity.ClassRoom;
import Entity.Students;

public class Insert {

	public static void main(String[] args) {
		
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("bhuvan");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction transaction = entityManager.getTransaction();
		 
		ClassRoom cls = new ClassRoom(101, "web_Dev", "A", "Prajwal");
		Students std1 = new Students(1, "bhuvan", "Male", 22, 1234567890l);
		Students std2 = new Students(2, "Priya", "FeMale",24, 5987654328l);
		
		ArrayList<Students> arrayList = new ArrayList<Students>();
		arrayList.add(std1);
		arrayList.add(std2);
		
		cls.setStudents(arrayList);
		
		transaction.begin();
		
		entityManager.persist(cls);
		entityManager.persist(std1);
		entityManager.persist(std2);
		
		System.out.println("Student data inserted sucessfully");
		
		transaction.commit();
		
		
	}
}
