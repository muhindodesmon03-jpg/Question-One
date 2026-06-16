public class LibraryDemo {

    public static void main(String[] args) {

        Library library = new Library();

        Book b1 =
                new Book("1001",
                        "Java Programming",
                        "Muhindo Desmon");

        Book b2 =
                new Book("1002",
                        "OOP Concepts",
                        "David Hope");

        Book b3 =
                new Book("1003",
                        "Data Structures",
                        "Mary");

        Member m1 =
                new Member("M01",
                        "Alice");

        Member m2 =
                new Member("M02",
                        "Brian");

        library.addBook(b1);
        library.addBook(b2);
        library.addBook(b3);

        library.registerMember(m1);
        library.registerMember(m2);

        System.out.println("BEFORE OPERATIONS");

        library.printLibrary();

        library.lendBook(
                b1,
                m1,
                "01/06/2026",
                "08/06/2026");

        library.lendBook(
                b1,
                m2,
                "02/06/2026",
                "09/06/2026");

        library.returnBook(
                b1,
                m1);

        library.lendBook(
                b1,
                m2,
                "03/06/2026",
                "10/06/2026");

        System.out.println();

        System.out.println("AFTER OPERATIONS");

        library.printLibrary();

    }

}