package Driver;

import java.util.ArrayList;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import Entity.Department;
import Entity.employee1;

public class Insert {

	public static void main(String[] args) {
		
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("bhuvan");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction transaction = entityManager.getTransaction();
		
		Department dept1 = new Department(3,"Cloud_Engineer");
		employee1 emp5 = new employee1(105,"Emanuel" , 1);
		employee1 emp6 = new employee1(106, "Darshan", 5);
		
		ArrayList<employee1> arrayList = new ArrayList<employee1>();
		arrayList.add(emp5);
		arrayList.add(emp6);
		
		dept1.setEmp(arrayList);
		
		transaction.begin();
		
		entityManager.persist(dept1);
		entityManager.persist(emp5);
		entityManager.persist(emp6);
		
		System.out.println("employee data inserted sucessfully");
		
		transaction.commit();
	}
}
