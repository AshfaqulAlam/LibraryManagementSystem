public class Main {
    public static void main(String[] args) {

        // ===== 1. Create Library =====
        Library library = new Library();

        // ===== 2. Create Books =====
        Book book1 = new Book("The Hobbit", "J.R.R. Tolkien", "978-0547928227", 3);
        Book book2 = new Book("Clean Code", "Robert C. Martin", "978-0132350884", 2);
        Book book3 = new Book("Design Patterns", "Erich Gamma", "978-0201633610", 1);

        // ===== 3. Add Books to Library =====
        library.addBook(book1);
        library.addBook(book2);
        library.addBook(book3);

        // ===== 4. Create Users =====
        User user1 = new User("Alice", 101);
        User user2 = new User("Bob", 102);

        // ===== 5. Add Users to Library =====
        library.addUser(user1);
        library.addUser(user2);

        // ===== 6. Print Library =====
        System.out.println("Initial Library:");
        System.out.println(library);

        // ===== 7. Find Book by Title =====
        Book foundBook = library.findBookByTitle("Clean Code");
        System.out.println("\nSearching for 'Clean Code': " + foundBook);

        // ===== 8. Borrow Book =====
        System.out.println("\nBorrowing 'The Hobbit' for Alice...");
        library.borrowBook(101, "978-0547928227");
        System.out.println("Alice's borrowed books: " + user1.getBorrowedBooks());

        // ===== 9. Try borrowing same book until no copies left =====
        System.out.println("\nBorrowing all copies of 'The Hobbit'...");
        library.borrowBook(102, "978-0547928227");
        library.borrowBook(101, "978-0547928227"); // should fail if no copies

        // ===== 10. Return Book =====
        System.out.println("\nReturning 'The Hobbit' from Alice...");
        library.returnBook(101, "978-0547928227");
        System.out.println("Alice's borrowed books after returning: " + user1.getBorrowedBooks());

        // ===== 11. Remove Book =====
        System.out.println("\nRemoving 'Clean Code' from library...");
        library.removeBook("978-0132350884");
        System.out.println(library);

        // ===== 12. Remove User =====
        System.out.println("\nRemoving Bob from library...");
        library.removeUser(102);
        System.out.println(library);

        // ===== Final State =====
        System.out.println("\nFinal Library State:");
        System.out.println(library);
    }
}
