package Entity;

import javax.persistence.Entity;
import javax.persistence.Id;

@Entity
public class Adhar {

	@Id
	private int Aid;
	private Long Anumber;
	public int getAid() {
		return Aid;
	}
	public void setAid(int aid) {
		Aid = aid;
	}
	public Long getAnumber() {
		return Anumber;
	}
	public void setAnumber(Long anumber) {
		Anumber = anumber;
	}
	public Adhar(int aid, Long anumber) {
		super();
		Aid = aid;
		Anumber = anumber;
	}
	public Adhar() {
		super();
		// TODO Auto-generated constructor stub
	}
	
}
