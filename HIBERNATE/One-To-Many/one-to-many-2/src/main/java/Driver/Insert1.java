package Driver;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import Entity.ClassRoom;
import Entity.Students;

public class Insert1 {

public static void main(String[] args) {
		
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("bhuvan");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction transaction = entityManager.getTransaction();
		
		Students std1 = new Students(1, "bhuvan", "Male", 22, 1234567890l);
		Students std2 = new Students(2, "Priya", "FeMale",24, 5987654328l);
		
		ClassRoom cls = entityManager.find(ClassRoom.class, 101);
		List<Students> std = cls.getStudents();
		
		std.add(std1);
		std.add(std2);
		
       transaction.begin();
		
		entityManager.persist(std1);
		entityManager.persist(std2);
		entityManager.merge(cls);
		
		transaction.commit();
		
}		
}
