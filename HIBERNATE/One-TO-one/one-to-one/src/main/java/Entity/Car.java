package Entity;

import javax.persistence.Entity;
import javax.persistence.OneToOne;

@Entity
public class Car {
	@javax.persistence.Id
	private int Id;
	private String Car_Name;
	private String Car_color;
	public int getId() {
		return Id;
	}
	public void setId(int id) {
		Id = id;
	}
	public String getCar_Name() {
		return Car_Name;
	}
	public void setCar_Name(String car_Name) {
		Car_Name = car_Name;
	}
	public String getCar_color() {
		return Car_color;
	}
	public void setCar_color(String car_color) {
		Car_color = car_color;
	}
	public Car(int id, String car_Name, String car_color) {
		super();
		Id = id;
		Car_Name = car_Name;
		Car_color = car_color;
	}
	public Car() {
		super();
		// TODO Auto-generated constructor stub
	}

	@OneToOne
	private Engine engine;
	public Engine getEngine() {
		return engine;
	}
	public void setEngine(Engine engine) {
		this.engine = engine;
	}
	
	
}