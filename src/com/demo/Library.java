package com.demo;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class Library 
{
	private List<BookDetails> books;
	private List<MemberDetails> members;
	
	public Library()
	{
		books = new ArrayList<BookDetails>();
		members = new ArrayList<MemberDetails>();
	}
	public void addBook(BookDetails book)
	{
		books.add(book);
		System.out.println("✅ Book added successfully!");
	}
	public void addMembers(MemberDetails member)
	{
		members.add(member);
		System.out.println("✅ Member added successfully!");
	}
	public void displayBookDetails()
	{
		if(books.isEmpty())
		{
			System.out.println("Not Available book details");
		}
		else 
		{
			for(BookDetails book : books)
			{
				System.out.println(book);
			}
		}
	}
	public void displayMemberDetails()
	{
		if(members.isEmpty())
		{
			System.out.println("Not Available Member details");
		}
		else 
		{
			for(MemberDetails member : members)
			{
				System.out.println(member);
			}
		}
	}
	
}
