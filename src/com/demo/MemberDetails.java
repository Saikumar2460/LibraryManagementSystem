package com.demo;

public class MemberDetails 
{
	private String id;
	private String name;
	private int age;
	private long mobileNumber;
	
	public MemberDetails() {}

	public MemberDetails(String name, int age, long mobileNumber) 
	{
		
		this.name = name;
		this.age = age;
		this.mobileNumber = mobileNumber;
		this.id = generateId();
	}

	public String generateId() {
		return name.substring(0,2).toUpperCase()+mobileNumber%100;
	}
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public long getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(long mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	@Override
	public String toString() {
		return "MemberDetails \nid=" + id + "\n name=" + name + "\n age=" + age + "\n mobileNumber=" + mobileNumber ;
	}
	
}
