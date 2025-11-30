import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Library library = new Library();
		Scanner sc = new Scanner(System.in);
		
		while(true) {
			System.out.println("\n ---LIBRARY MANAGEMENT SYSTEM ---");
			System.out.println("1.Add Book");
			System.out.println("2.View Books");
			System.out.println("3.Add Member");
			System.out.println("4.View Members");
			System.out.println("5.Issue Book");
			System.out.println("6.Return Book");
			System.out.println("7.Exit");
			System.out.println("Enter your choice:");
			int choice = sc.nextInt();
			
			switch(choice) {
			case 1:
				System.out.println("Enter Book ID:");
				int id = sc.nextInt();
				sc.nextLine();
				System.out.println("Enter Title");
				String title = sc.nextLine();
				System.out.println("Enter Author:");
				String author = sc.nextLine();
				library.addBook(new Book(id,title,author, false));
				break;
			case 2:
				library.viewBooks();
				break;
			case 3:
				System.out.println("Enter Member ID:");
				int mId = sc.nextInt();
				sc.nextLine();
				System.out.println("Enter Member Name:");
				String name = sc.nextLine();
				break;
			case 4:
				library.viewMembers();
				break;
			case 5:
				System.out.println("Enter Book ID to issue:");
				int iId = sc.nextInt();
				library.issueBook(iId);
				break;
			case 6:
				System.out.println("Enter book ID to return:");
				int rId = sc.nextInt();
				library.returnBook(rId);
				break;
			case 7:
				System.out.println("Exiting...Thank you!");
				System.exit(0);
			default:
				System.out.println("Invalid choice!");
			}
			
		}
	}

}
