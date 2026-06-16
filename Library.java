import java.util.ArrayList;

public class Library {

    private ArrayList<Book> books;
    private ArrayList<Member> members;

    public Library() {
        books = new ArrayList<>();
        members = new ArrayList<>();
    }

    public void addBook(Book book) {
        books.add(book);
    }

    public void registerMember(Member member) {
        members.add(member);
    }

    public Book searchBook(String title) {

        for (Book book : books) {

            if (book.getTitle().equalsIgnoreCase(title)) {
                return book;
            }
        }

        return null;
    }

    public void lendBook(Book book,
                         Member member,
                         String borrowDate,
                         String dueDate) {

        if (!book.isAvailable()) {

            System.out.println("Book already on loan.");

            return;
        }

        Loan loan =
                new Loan(book,
                        member,
                        borrowDate,
                        dueDate);

        member.addLoan(loan);

        book.setAvailable(false);

        System.out.println("Book successfully lent.");
    }

    public void returnBook(Book book,
                           Member member) {

        Loan found = null;

        for (Loan loan : member.getLoans()) {

            if (loan.getBook() == book) {

                found = loan;

                break;
            }
        }

        if (found != null) {

            member.removeLoan(found);

            book.setAvailable(true);

            System.out.println("Book returned.");
        }

    }

    public void printLibrary() {

        System.out.println("BOOKS");

        for (Book b : books) {

            System.out.println(b);
        }

        System.out.println();

        System.out.println("MEMBERS");

        for (Member m : members) {

            System.out.println(m);
        }

    }

}