package com.piyuandjava;

public class Student {
	// How to Initialize Value in Spring
   private	int id;
   private String name;
   private String address;

	void display() {
		System.out.println("ID          :" + id);
		System.out.println("NAME        :" + name);
		System.out.println("ADDRESS     :" + address);
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	
}
