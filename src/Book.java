public class Book {

    private String title;
    private String  author;
    private String isbn;
    private int copies;


    public Book(String title,String author, String isbn, int copies)
    {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.copies = copies;

    }


    public String getTitle()
    {
        return title;

    }

    public String getAuthor() {

        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    public int getCopies() {
        return copies;
    }

    public void setCopies(int newCopies) {
        this.copies = newCopies;
    }

    public void setAuthor(String newAuthor) {
        this.author = newAuthor;
    }

    public void setTitle(String newTitle) {
        this.title = newTitle;
    }

    public String toString()
    {

        return "Title: " + title + ", Author: " + author + ", ISBN: " + isbn + ", Copies: " + copies;

    }

}
