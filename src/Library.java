import java.util.ArrayList;

public class Library {
    private ArrayList<Book> books;
    private ArrayList<User> users;


    public Library() {

        books = new ArrayList<>();
        users = new ArrayList<>();

    }

    public ArrayList<Book> getBooks() {
        return books;

    }

    public void addBook(Book book) {

        books.add(book);

    }

    public void addUser(User user) {

        users.add(user);
    }

    public void removeBook(String isbn) {
        books.removeIf(book -> book.getIsbn().equals(isbn));

    }

    public void removeUser(int id) {
        users.removeIf(user -> user.getId() == (id));

    }

    public Book findBookByTitle(String title)
    {
        for(Book b: books)
        {
            if(b.getTitle().equals(title))
            {

                return b;
            }


        }

        return null;
    }

    public User findUserById(int id)
    {
        for(User u: users)
        {
            if(u.getId() == (id))
            {

                return u;
            }

        }

        return null;
    }


    private Book findBookByIsbn(String isbn) {
        for (Book b : books) {
            if (b.getIsbn().equals(isbn)) {
                return b;
            }
        }
        return null;
    }



    public boolean borrowBook(int userId, String isbn) {
        User user = findUserById(userId);
        if (user == null) {
            System.out.println("User not found.");
            return false;
        }

        Book book = findBookByIsbn(isbn);
        if (book == null) {
            System.out.println("Book not found.");
            return false;
        }

        if (book.getCopies() <= 0) {
            System.out.println("No copies available.");
            return false;
        }

        user.borrowBook(book);
        book.setCopies(book.getCopies() - 1);
        return true;
    }


    public boolean returnBook(int userId, String isbn)
    {
        User user = findUserById(userId);

        if(user == null) return false;

        Book book = findBookByIsbn(isbn);

        if(book == null) return false;

        if(!user.getBorrowedBooks().contains(book)) return false;


        user.returnBook(book);
        book.setCopies(book.getCopies() + 1);


        return true;

    }


    @Override
    public String toString()
    {
        return "Library: " + books.size() + " books, " + users.size() + " users.";
    }










}



