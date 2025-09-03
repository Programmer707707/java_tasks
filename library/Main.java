import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        while (true) {
            System.out.println("\nLibrary Menu:");
            System.out.println("1. Add a book");
            System.out.println("2. Show all books");
            System.out.println("3. Get book information by id");
            System.out.println("4. Delete a book");
            System.out.println("5. Exit");

            System.out.print("Choose: ");
            int choice = sc.nextInt();
            sc.nextLine();

            if (choice == 1) {
                System.out.print("Book id: ");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.print("Book title: ");
                String title = sc.nextLine();
                System.out.print("Author: ");
                String author = sc.nextLine();

                Book book = new Book(id, title, author);
                library.addBook(book);
                System.out.println("Book added!");

            } else if (choice == 2) {
                System.out.println("All books:");
                for (Book b : library.getAllBooks()) {
                    System.out.println(b);
                }

            } else if (choice == 3) {
                System.out.print("Enter book id: ");
                int id = sc.nextInt();
                Book book = library.getBookById(id);
                if (book != null) {
                    System.out.println("Book info: " + book);
                } else {
                    System.out.println("Book not found.");
                }

            } else if (choice == 4) {
                System.out.print("Enter book id to delete: ");
                int id = sc.nextInt();
                if (library.deleteBook(id)) {
                    System.out.println("Book deleted.");
                } else {
                    System.out.println("Book not found.");
                }

            } else if (choice == 5) {
                System.out.println("Stopping...");
                break;
            } else {
                System.out.println("Invalid choice.");
            }
        }

        sc.close();
    }
}
