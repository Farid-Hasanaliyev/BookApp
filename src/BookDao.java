public class BookDao {
    private static final int MAX_BOOKS = 10;
    private final Book[] books = new Book[MAX_BOOKS];

    public void save(Book book) {
        for (int i = 0; i < books.length; i++) {
            if (books[i] == null) {
                books[i] = book;
                return;
            }
        }
        throw new RuntimeException("Book storage is full (max " + MAX_BOOKS + ")");
    }

    public Book[] findAll() {
        return books;
    }

    public Book findById(int id) {
        for (Book b : books) {
            if (b != null && b.getId() == id) {
                return b;
            }
        }
        return null;
    }

    public boolean deleteById(int id) {
        for (int i = 0; i < books.length; i++) {
            if (books[i] != null && books[i].getId() == id) {
                books[i] = null;
                return true;
            }
        }
        return false;
    }
}
