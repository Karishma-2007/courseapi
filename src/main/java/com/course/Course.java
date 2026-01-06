package com.course;                             //Data Class

public class Course {

	private Long id;
	private String name;
	private double price;                      //represents real-world data.
	
	public Course() {}
	
	public Course(Long id, String name, double price) {
		this.id=id;
		this.name=name;
		this.price=price;
	}
	public Long getId() {
		return id;
	}
	public void setId(Long id) {                    //getters/setters to convert JSON ↔ Object
		this.id=id;
	}
	public String getName() {
		return name; 
	}
	public void setName(String name) {
		this.name=name;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price=price;
	}
}
