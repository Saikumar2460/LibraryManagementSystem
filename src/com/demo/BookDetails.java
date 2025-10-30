package com.demo;

public class BookDetails 
{
	private String id;
	private String name;
	private String author;
	private double price;
	private String gener;
	private boolean isIssued;
	
	public BookDetails(String name, String author, double price, String gener) 
	{
		
		this.name = name;
		this.author = author;
		this.price = price;
		this.gener = gener;
		this.id = generateId();
		this.isIssued = false;
	}
	public String generateId()
	{
		return name.substring(0,2).toUpperCase()+author.substring(0,2).toUpperCase();
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public String getAuthor() {
		return author;
	}
	public void setAuthor(String author) {
		this.author = author;
	}
	public double getPrice() {
		return price;
	}
	public void setPrice(double price) {
		this.price = price;
	}
	public String getGener() {
		return gener;
	}
	public void setGener(String gener) {
		this.gener = gener;
	}
	public boolean isIssued() {
		return isIssued;
	}
	public void setIssued(boolean isIssued) {
		this.isIssued = isIssued;
	}
	@Override
	public String toString() {
		return "BookDetails :- \nid=" + id + " \nname=" + name + " \nauthor=" + author + " \nprice=" + price + " \ngener="
				+ gener + " \nisIssued=" + isIssued + "\n";
	}
	
	
	
	
	
}
