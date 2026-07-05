package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component  //Used to create an object for this class by springcontainer(singleton--Will create object only once and calls based on the instance)
@Scope(value="prototype") //prototype--Creates an object for each instance
public class Alien {
	private int aid;
	private String aname;
	private String tech;
	
	@Autowired  //Used to link both the objects.--This class will search(using class type) for the other class object in springcontainer.
	@Qualifier("lap1") //used to search object by using name in springcontainer
	private Laptop laptop;
	public Alien() {
		super();
		System.out.println("Object Created");
	}
	public int getAid() {
		return aid;
	}
	public void setAid(int aid) {
		this.aid = aid;
	}
	public String getAname() {
		return aname;
	}
	public void setAname(String aname) {
		this.aname = aname;
	}
	public String getTech() {
		return tech;
	}
	public void setTech(String tech) {
		this.tech = tech;
	}
	
	public Laptop getLaptop() {
		return laptop;
	}
	public void setLaptop(Laptop laptop) {
		this.laptop = laptop;
	}
	public void show() {
		System.out.println("In show");
		laptop.compile();
	}
	
}
