public class BookService {
    private final BookDao dao = new BookDao();

    public void addBook(int id, String title) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID must be positive.");
        }
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be empty.");
        }
        if (dao.findById(id) != null) {
            throw new IllegalArgumentException("Book with ID " + id + " already exists.");
        }
        dao.save(new Book(id, title));
    }

    public Book[] getAllBooks() {
        return dao.findAll();
    }

    public boolean deleteBook(int id) {
        return dao.deleteById(id);
    }
}
