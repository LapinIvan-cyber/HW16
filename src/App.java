// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.printf("Hello and welcome!");
        for (int i = 1; i <= 5; i++) {
            System.out.println("i = " + i);
            class Author {
                private String firstName; //
                private String lastName;

                public Author(String firstName, String lastName) {
                    this.firstName = firstName;
                    this.lastName = lastName;
                }

                public String getFirstName() {
                    return firstName;
                }

                public String getLastName() {
                    return lastName;
                }
            }

            class Book {
                private String title;
                private Author author;
                private int publicationYear;

                public Book(String title, Author author, int publicationYear) {
                    this.title = title;
                    this.author = author;
                    this.publicationYear = publicationYear;
                }

                public String getTitle() {
                    return title;
                }

                public Author getAuthor() {
                    return author;
                }

                public int getPublicationYear() {
                    return publicationYear;
                }

                public void setPublicationYear(int publicationYear) {
                    this.publicationYear = publicationYear;
                }
            }

            class LibraryApp {
                public static void main(String[] args) {

                    Author author1 = new Author("Leo", "Tolstoy");
                    Author author2 = new Author("Fyodor", "Dostoevsky");

                    Book book1 = new Book("War and Peace", author1, 1869);
                    Book book2 = new Book("Crime and Punishment", author2, 1866);

                    System.out.println("Книга: " + book1.getTitle() + ", Автор: " + book1.getAuthor().getFirstName() + " " + book1.getAuthor().getLastName() + ", Год публикации: " + book1.getPublicationYear());
                    System.out.println("Книга: " + book2.getTitle() + ", Автор: " + book2.getAuthor().getFirstName() + " " + book2.getAuthor().getLastName() + ", Год публикации: " + book2.getPublicationYear());

                    book1.setPublicationYear(1873);
                    System.out.println("Обновленный год публикации для книги + book1.getTitle() + : " + book1.getPublicationYear());
                }
            }
        }
    }
}