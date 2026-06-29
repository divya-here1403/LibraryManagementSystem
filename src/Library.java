import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books;
    private ArrayList<Member> members;

    // Constructor
    public Library() {
        books = new ArrayList<>();
        members = new ArrayList<>();
    }

    // Add Book
    public void addBook(Book book) {
        books.add(book);
    }

    // Add Member
    public void addMember(Member member) {
        members.add(member);
    }

    // Find Book by ISBN
    public Book findBookByISBN(String isbn) {
        for (Book book : books) {
            if (book.getIsbn().equalsIgnoreCase(isbn)) {
                return book;
            }
        }
        return null;
    }

    // Find Member by ID
    public Member findMemberById(String memberId) {
        for (Member member : members) {
            if (member.getMemberId().equalsIgnoreCase(memberId)) {
                return member;
            }
        }
        return null;
    }

    // Search Books
    public void searchBook(String keyword) {
        boolean found = false;

        for (Book book : books) {
            if (book.getTitle().toLowerCase().contains(keyword.toLowerCase())
                    || book.getAuthor().toLowerCase().contains(keyword.toLowerCase())) {

                book.displayInfo();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Book Found!");
        }
    }

    // Display All Books
    public void displayAllBooks() {

        if (books.isEmpty()) {
            System.out.println("No Books Available!");
            return;
        }

        for (Book book : books) {
            book.displayInfo();
        }
    }

    // Display Available Books
    public void displayAvailableBooks() {

        boolean found = false;

        for (Book book : books) {
            if (book.isAvailable()) {
                book.displayInfo();
                found = true;
            }
        }

        if (!found) {
            System.out.println("No Available Books!");
        }
    }

    // Borrow Book
    public void borrowBook(String memberId, String isbn) {

        Member member = findMemberById(memberId);
        Book book = findBookByISBN(isbn);

        if (member == null) {
            System.out.println("Member Not Found!");
            return;
        }

        if (book == null) {
            System.out.println("Book Not Found!");
            return;
        }

        if (member.borrowBook(book)) {
            System.out.println("Book Borrowed Successfully!");
        } else {
            System.out.println("Book Already Borrowed!");
        }
    }

    // Return Book
    public void returnBook(String memberId, String isbn) {

        Member member = findMemberById(memberId);
        Book book = findBookByISBN(isbn);

        if (member == null || book == null) {
            System.out.println("Invalid Member or Book!");
            return;
        }

        if (member.returnBook(book)) {
            System.out.println("Book Returned Successfully!");
        } else {
            System.out.println("Book was not borrowed!");
        }
    }
}