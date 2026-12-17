package Driver;

import java.util.List;
import java.util.Scanner;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import javax.persistence.Query;

import Entity.Student;

public class Positional {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the Name: ");
		String name = sc.next();
		System.out.println("enter the Age: ");
		int age = sc.nextInt();
		
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("bhuvan");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		
		Query query = entityManager.createQuery("select s from Student s where s.name=?1 and s.age=?2");
		query.setParameter(1, name);
		query.setParameter(2, age);

		
		List<Student> list = query.getResultList();
		
		for (Student student : list) {
			
			System.out.println(student.getId());
			System.out.println(student.getName());
			System.out.println(student.getAge());
			System.out.println("------------------------");
			  
	
		}
	}
}
