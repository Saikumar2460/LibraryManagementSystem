package com.demo;

import java.util.Scanner;

public class MainClass 
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		Library library = new Library();
		boolean flag = true;
		while(flag)
		{
			System.out.println("===========Library Management System===========");
			System.out.println("1.Add Book Detais \n2.Add Member Details \n3.View Book Details \n4.View Member Details \n5.Exit");
			switch(sc.nextInt())
			{
				case 1 :
						{
							System.out.println("Enter Book Name");
							String name = sc.next();
							System.out.println("Enter Author Name");
							String author = sc.next();
							System.out.println("Enter Book Price");
							double price = sc.nextDouble();
							System.out.println("Enter Book Gener");
							String genre = sc.next();
							BookDetails book = new BookDetails(name, author, price, genre);
							library.addBook(book);
						}
						break;
				case 2 :
						{
							System.out.println("Enter Member Name");
							String name = sc.next();
							System.out.println("Enter Age");
							int age = sc.nextInt();
							System.out.println("Enter Mobile Number");
							long mobileNumber = sc.nextLong();
							MemberDetails member = new MemberDetails(name, age, mobileNumber);
							library.addMembers(member);
						}
						break;
				case 3 :
						{
							library.displayBookDetails();
						}
						break;
				case 4 :
						{
							library.displayMemberDetails();
						}
						break;
				case 5 :
						{
							flag =false;
							System.out.println("Thank you......");
						}
						break;
				default : System.out.println("Invalid Input Check once");
				
			}
		}
	}
}
