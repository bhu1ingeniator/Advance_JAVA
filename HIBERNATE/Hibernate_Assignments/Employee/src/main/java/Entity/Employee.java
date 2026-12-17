package Entity;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Employee {

	@Id
	private int ID;
	private String Name;
	private String role;
	private int Phnum;
	public int getID() {
		return ID;
	}
	public void setID(int iD) {
		ID = iD;
	}
	public String getName() {
		return Name;
	}
	public void setName(String name) {
		Name = name;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	public int getPhnum() {
		return Phnum;
	}
	public void setPhnum(int phnum) {
		Phnum = phnum;
	}
	public Employee(int iD, String name, String role, int phnum) {
		super();
		ID = iD;
		Name = name;
		this.role = role;
		Phnum = phnum;
	}
	public Employee() {
		super();
		// TODO Auto-generated constructor stub
	}
	

}
