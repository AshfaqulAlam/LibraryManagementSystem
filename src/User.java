import java.util.ArrayList;

public class User
{
    private String name;
    private int id;
    private ArrayList<Book>borrowedBooks;

    public User(String name,int id)
    {
        this.name = name;
        this.id = id;
        borrowedBooks = new ArrayList<>();
    }

    public String getName() {
        return name;
    }

    public int getId() {
        return id;
    }

    public ArrayList<Book> getBorrowedBooks() {
        return borrowedBooks;
    }


    public int numberOfBooksBorrowed()
    {
         return borrowedBooks.size();

    }


    public void borrowBook (Book book)
    {

        borrowedBooks.add(book);

    }

    public void returnBook(Book book)
    {

        borrowedBooks.remove(book);
    }


    @Override
    public String toString()
    {


        return "User: " + name + " (ID: " + id + "), Borrowed Books: " + numberOfBooksBorrowed();
    }


}