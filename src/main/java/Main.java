import java.time.LocalDate;

public class Main {
    public static void main(String[] args){

        DatabaseManager db = DatabaseManager.getInstance();


        Books books = Books.builder()
                .Title("Harry Potter Goblet of Fire")
                .Author("J.K. Rowling")
                .ISBN("978-0-36-40615-8")
                .Date(LocalDate.of(2008,6,14))
                .availability(false)
                .build();
        db.InsertToBooks(books);

        db.getBooks();

        db.updateAvailability(true, "978-0-306-40615-7");

        Member member = Member.builder()
                .name("J.K. Rowling")
                .phone_Number("0123456789")
                .email("jkrowl@gmail.com")
                .build();
        db.InsertToMember(member);


        Borrow borrow = Borrow.builder()
                .bookID("978-0-306-40615-7")
                .memberID(1)
                .borrowDate(LocalDate.now())
                .dueDate(LocalDate.now())
                .build();
        db.InsertToBorrowed(borrow);

    }
}
