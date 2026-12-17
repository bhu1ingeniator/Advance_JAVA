package Driver;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import Entity.Department;
import Entity.employee1;

public class Delete {

public static void main(String[] args) {
		
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("bhuvan");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction transaction = entityManager.getTransaction();
		
		// Delete emp from a dept
//		Department dept = entityManager.find(Department.class, 1);
//		employee1 emp1 = entityManager.find(employee1.class, 108);
//		
//		if(dept!=null && emp1!=null && dept.getEmp().contains(emp1)) {
//			transaction.begin();
//			dept.getEmp().remove(emp1);
//			entityManager.remove(emp1);
//			
//			transaction.commit();
//			System.out.println("Employee details deleted");
//		}else {
//			System.out.println("Employee details found not");
//		}
		
		//Delete All the emp from a Dept
		
		Department dept = entityManager.find(Department.class, 3);
		
		if(dept!=null) {
			List<employee1> list = dept.getEmp();
			transaction.begin();
			
			for(employee1 emp: list) {
				entityManager.remove(emp);
		}
			dept.getEmp().clear();
			transaction.commit();
			System.out.println("Emp details deleted from dept 3");
		}else {
			System.out.println("dept not found");
		}
}
}
