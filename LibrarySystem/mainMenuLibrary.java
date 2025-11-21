import java.util.Scanner;
public class mainMenuLibrary
{
	public static void main(String args[])
	{
		Scanner sc=new Scanner(System.in);
	    boolean process=true;
		library lib=new library();
	    do
	    {
		    System.out.println("........................");
	        System.out.println(".  Library Management  .");
	        System.out.println("........................");
	        System.out.println(".  1.Add Book          .");
	        System.out.println(".  2.Issue Books       .");
	        System.out.println(".  3.List Of Books     .");
	        System.out.println(".  4.List Of Members   .");
	        System.out.println(".  5.Return Books      .");
		    System.out.println(".  6.Exit              .");
	        System.out.println("........................");
		
		    System.out.print("Enter your Choice : ");
		    int choice=sc.nextInt();
		    switch(choice)
		    {
			    case 1:
			        System.out.println("...Add Book..."); 
					lib.addBook();
					break;
				 
			    case 2:
			        System.out.println("...Issue Books...");
					lib.issueBooks();
					break;
			
			    case 3: 
			        System.out.println("...List Of Books...");
					lib.listOfBooks();
					break;
			
			    case 4:
			        System.out.println("...List Of Members...");
					lib.listOfMembers();
					break;
			
			    case 5:
			        System.out.println("...Return Books...");
					lib.returnBook();
					break;
			
			    case 6:
			        System.out.println("...Exit...");
				    process=false;
					break;
		    }
	    }
		while(process);
	}
}