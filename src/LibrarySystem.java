import java.util.Scanner;

public class LibrarySystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        int choice;

        do {

            System.out.println("\n========== LIBRARY MANAGEMENT SYSTEM ==========");
            System.out.println("1. Add Book");
            System.out.println("2. Add Member");
            System.out.println("3. Display All Books");
            System.out.println("4. Display Available Books");
            System.out.println("5. Search Book");
            System.out.println("6. Borrow Book");
            System.out.println("7. Return Book");
            System.out.println("8. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:

                    System.out.print("Enter ISBN: ");
                    String isbn = sc.nextLine();

                    System.out.print("Enter Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author: ");
                    String author = sc.nextLine();

                    System.out.print("Enter Genre: ");
                    String genre = sc.nextLine();

                    Book book = new Book(isbn, title, author, genre);

                    library.addBook(book);

                    System.out.println("Book Added Successfully!");

                    break;

                case 2:

                    System.out.print("Enter Member ID: ");
                    String memberId = sc.nextLine();

                    System.out.print("Enter Member Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Contact: ");
                    String contact = sc.nextLine();

                    Member member = new Member(memberId, name, contact);

                    library.addMember(member);

                    System.out.println("Member Registered Successfully!");

                    break;

                case 3:

                    library.displayAllBooks();

                    break;

                case 4:

                    library.displayAvailableBooks();

                    break;

                case 5:

                    System.out.print("Enter Title or Author: ");
                    String keyword = sc.nextLine();

                    library.searchBook(keyword);

                    break;

                case 6:

                    System.out.print("Enter Member ID: ");
                    String borrowMember = sc.nextLine();

                    System.out.print("Enter Book ISBN: ");
                    String borrowISBN = sc.nextLine();

                    library.borrowBook(borrowMember, borrowISBN);

                    break;

                case 7:

                    System.out.print("Enter Member ID: ");
                    String returnMember = sc.nextLine();

                    System.out.print("Enter Book ISBN: ");
                    String returnISBN = sc.nextLine();

                    library.returnBook(returnMember, returnISBN);

                    break;

                case 8:

                    System.out.println("Thank You for Using Library Management System!");

                    break;

                default:

                    System.out.println("Invalid Choice!");

            }

        } while (choice != 8);

        sc.close();
    }
}