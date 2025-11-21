import java.util.Scanner;
public class Library
{
	Scanner sc=new Scanner(System.in);
	Book books[]=new Book[50];
	Member members[]=new Member[50];
	int bookCount=0;
	int memberCount=0;
	
	public void addBook()
	{
		System.out.print("Enter BookId : ");
		String bookId=sc.nextLine();
		System.out.print("Enter Book Name : ");
		String bookName=sc.nextLine();
		System.out.print("Enter Author Name : ");
		String author=sc.nextLine();
		books[bookCount++]=new Book(bookId,bookName,author);
		System.out.println("Book is Added Successfully");
	}
	
	public void listOfBooks()
	{
		for(int i=0;i<bookCount;i++)
		{
			Book b=books[i];
			System.out.println((i+1)+") Book Id : "+b.getBookId()+" Book Name : "+b.getBookName()+" Author : "+b.getAuthor());
		}
	}
	
	public void issueBooks()
	{
		System.out.print("Enter BookId : ");
		String bookId=sc.nextLine();
		System.out.print("Enter Book Name : ");
		String bookName=sc.nextLine();
		boolean matched=false;
		for(int i=0;i<bookCount;i++)
		{
			if(books[i].getBookId().equals(bookId) && books[i].getBookName().equals(bookName))
			{
				matched=true;
			}
			
		}
		if(!matched)
		{
			System.out.println("This Book is Not Available");
			return;
		}
		else
		{
			for(int j=0;j<memberCount;j++)
		        {
			        if(members[j].getBookId().equals(bookId) && members[j].getBookName().equals(bookName))
			        {
				        System.out.println("This Book is Already issued");
				        return;
			        }
		        }
		}
		
		System.out.print("Enter Your Id : ");
		String memberId=sc.nextLine();
		System.out.print("Enter Your Name : ");
		String memberName=sc.nextLine();
	    System.out.print("Enter Member Type ( Student / Staff ) : ");
		String memberType=sc.nextLine();
		members[memberCount++]=new Member(bookId,bookName,memberId,memberName,memberType);
		System.out.println("Added Successfully");
	}
	
	public void listOfMembers()
	{
		for(int i=0;i<memberCount;i++)
		{
			Member m=members[i];
			System.out.println((i+1)+") Member Id : "+m.getMemberId()+" Member Name : "+m.getMemberName()+" Member Type : "+m.getMemberType()+" Book Id : "+m.getBookId()+" Book Name : "+m.getBookName());
		}
	}
	
	public void returnBook()
	{
		System.out.print("Enter Your Id : ");
		String memberId=sc.nextLine();
		System.out.print("Enter Your Name : ");
		String memberName=sc.nextLine();
		boolean same=false;
		for(int i=0;i<memberCount;i++)
		{
			if(members[i].getMemberId().equals(memberId) && members[i].getMemberName().equals(memberName))
			{
				same=true;
                break;				
			}
		}
		if(!same)
		{
			System.out.println("Not matched");
		}
		else
		{
			
			System.out.println("Your Book Is Returned Successfully");
		}
	}
}