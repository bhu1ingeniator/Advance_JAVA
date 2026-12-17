package Driver;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import Entity.Department;
import Entity.employee1;

public class FetchAll {

public static void main(String[] args) {
		
		EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("bhuvan");
		EntityManager entityManager = entityManagerFactory.createEntityManager();
		EntityTransaction transaction = entityManager.getTransaction();
		
		
		List<Department> res = entityManager.createQuery("select d from Department d",Department.class).getResultList();
		
		if(res.isEmpty()) {
			System.out.println("Data Not found");
		}
		for(Department department:res) {
			System.out.println("Dep_ID: "+department.getDep_ID());
			System.out.println("Dep_Name: "+department.getDep_Name());
			
			List<employee1> list = department.getEmp();
			
			for(employee1 emp:list) {
				System.out.println("Emp_Id: "+emp.getEmp_ID());
				System.out.println("Emp_Name: "+emp.getEmp_Name());
				System.out.println("Emp_Exp: "+emp.getEmp_Exp());
				System.out.println("*******************************");
			}
		}
}
}
