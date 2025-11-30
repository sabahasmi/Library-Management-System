import java.util.ArrayList;

public class Library {
	ArrayList<Book> books = new ArrayList<>();
	ArrayList<Member> members = new ArrayList<>();
	
	public void addBook(Book b) {
		books.add(b);
		System.out.println("books added successfully!");
		
	}
	public void viewBooks() {
		if(books.isEmpty()) {
			System.out.println("No books avialabel");
			return;
		}
		for(Book b:books) {
			System.out.println(b);
		}
	}
	public void addMember(Member m) {
		members.add(m);
		System.out.println("Member added successfully!");
	}
	public void viewMembers() {
		if(members.isEmpty()) {
			System.out.println("No memeber found.");
			return;
		}
		for(Member m:members) {
			System.out.println(m);
		}
	}
	public void issueBook(int bookId) {
		for(Book b:books) {
			if(b.getId()==bookId) {
				if(!b.isIssued()) {
					b.setIssued(true);
					System.out.println("Book issued successfully!");
				}else {
					System.out.println("Book already issued!");
				}
				return;
			}
		}
		System.out.println("Book not found!");
	}
	public void returnBook(int bookId) {
		for(Book b:books) {
			if(b.getId()==bookId) {
				if(b.isIssued()) {
					b.setIssued(false);
					System.out.println("Book return successfully!");
					
				}
				return;
			}
		}
		System.out.println("Book not found!");
	}
}
