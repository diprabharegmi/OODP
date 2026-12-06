package Workshop;

public class Book {

    String title;
    String author;
    int year;

    Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    @Override
    public String toString() {
        return "Title: " + title +
               ", Author: " + author +
               ", Year: " + year;
    }

    public static void main(String[] args) {

        Book book = new Book("Harry Potter", "J.K Rowling", 2007);

        System.out.println(book);
    }
}


