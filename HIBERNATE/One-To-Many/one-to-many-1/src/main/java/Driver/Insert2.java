package Driver;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import Entity.Department;
import Entity.employee1;

public class Insert2 {

	public static void main(String[] args) {
		
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("bhuvan");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction transaction = entityManager.getTransaction();
		
		employee1 emp7 = new employee1(107,"Balaji" , 6);
		employee1 emp8 = new employee1(108, "Sakshi", 6);
		
		Department dept = entityManager.find(Department.class, 1);
		List<employee1> emp = dept.getEmp();
		
		emp.add(emp7);
		emp.add(emp8);
		
		transaction.begin();
		
		entityManager.persist(emp7);
		entityManager.persist(emp8);
		entityManager.merge(dept);
		
		transaction.commit();	
	}
}


// one student many courses(aasignment)