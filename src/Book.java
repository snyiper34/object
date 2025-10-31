public class Book {
    private final String name;
    private int bookAge;
    private final Author author;

    public Book(String name, int bookAge, String authorFirstName, String authorLastName) {
        this.name = name;
        this.bookAge = bookAge;
        this.author = new Author(authorFirstName, authorLastName);
    }

    public String getName() {
        return this.name;
    }

    public int getBookAge() {
        return this.bookAge;
    }

    public Author getAuthor() {
        return this.author;
    }

    public void setBookAge(int bookAge) {
        this.bookAge = bookAge;
    }
}