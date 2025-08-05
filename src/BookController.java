import java.util.Scanner;

public class BookController {
    private final BookService service = new BookService();
    private final Scanner scanner = new Scanner(System.in);

    public void run() {
        while (true) {
            printMenu();
            int choice = readInt("Choose an option: ");
            switch (choice) {
                case 1: handleAdd();     break;
                case 2: handleListAll(); break;
                case 3: handleDelete();  break;
                case 0:
                    System.out.println("Exiting Book Console App.");
                    return;
                default:
                    System.out.println("Invalid option; please try again.");
            }
        }
    }

    private void printMenu() {
        System.out.println("\n--- Book Console App ---");
        System.out.println("1. Add new book");
        System.out.println("2. View all books");
        System.out.println("3. Delete book by ID");
        System.out.println("0. Exit");
    }

    private void handleAdd() {
        try {
            int id = readInt("Enter book ID: ");
            System.out.print("Enter book title: ");
            String title = scanner.nextLine().trim();
            service.addBook(id, title);
            System.out.println("Book added successfully!");
        } catch (IllegalArgumentException ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }

    private void handleListAll() {
        Book[] all = service.getAllBooks();
        System.out.println("\nAll books:");
        boolean any = false;
        for (Book b : all) {
            if (b != null) {
                System.out.println(" - " + b);
                any = true;
            }
        }
        if (!any) {
            System.out.println(" (no books found)");
        }
    }

    private void handleDelete() {
        int id = readInt("Enter book ID to delete: ");
        boolean removed = service.deleteBook(id);
        if (removed) {
            System.out.println("Book with ID " + id + " deleted.");
        } else {
            System.out.println("No book with ID " + id + " found.");
        }
    }

    private int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }
}
