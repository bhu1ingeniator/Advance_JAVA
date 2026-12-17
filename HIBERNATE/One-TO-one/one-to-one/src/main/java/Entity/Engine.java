package Entity;

import javax.persistence.Entity;

@Entity
public class Engine {

	@javax.persistence.Id
	private int Id;
	private String Type;
	private int  cc;
	public int getId() {
		return Id;
	}
	public void setId(int id) {
		Id = id;
	}
	public String getType() {
		return Type;
	}
	public void setType(String type) {
		Type = type;
	}
	public int getCc() {
		return cc;
		
	}
	public void setCc(int cc) {
		this.cc = cc;
	}
	public Engine(int id, String type, int cc) {
		super();
		Id = id;
		Type = type;
		this.cc = cc;
	}
	public Engine() {
		super();
		// TODO Auto-generated constructor stub
	}
	public String getEngineVarient() {
		// TODO Auto-generated method stub
		return null;
	}
	
	
}
