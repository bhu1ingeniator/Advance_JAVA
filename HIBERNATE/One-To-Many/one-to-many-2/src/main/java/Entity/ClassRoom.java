package Entity;

import java.util.List;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;

@Entity
public class ClassRoom {

	@Id
	private int Cls_Id;
	private String Cls_Name;
	private String Cls_Section;
	private String Cls_Teacher;
	public int getCls_Id() {
		return Cls_Id;
	}
	public void setCls_Id(int cls_Id) {
		Cls_Id = cls_Id;
	}
	public String getCls_Name() {
		return Cls_Name;
	}
	public void setCls_Name(String cls_Name) {
		Cls_Name = cls_Name;
	}
	public String getCls_Section() {
		return Cls_Section;
	}
	public void setCls_Section(String cls_Section) {
		Cls_Section = cls_Section;
	}
	public String getCls_Teacher() {
		return Cls_Teacher;
	}
	public void setCls_Teacher(String cls_Teacher) {
		Cls_Teacher = cls_Teacher;
	}
	public ClassRoom(int cls_Id, String cls_Name, String cls_Section, String cls_Teacher) {
		super();
		Cls_Id = cls_Id;
		Cls_Name = cls_Name;
		Cls_Section = cls_Section;
		Cls_Teacher = cls_Teacher;
	}
	public ClassRoom() {
		super();
		// TODO Auto-generated constructor stub
	}
	
	@OneToMany
	private List<Students>std;
	public List<Students> getStudents() {
		return std;
	}
	public void setStudents(List<Students> students) {
		this.std = std;
	}
	
}
