import java.sql.*;

public class DatabaseManager {
    private static DatabaseManager instance = null;

    private DatabaseManager(){}

    public static DatabaseManager getInstance(){
        if (instance == null){
            instance = new DatabaseManager();
        }
        return instance;
    }

    public Connection connectTo() throws SQLException {
        return DriverManager.getConnection("jdbc:mysql://127.0.0.1:3306/mydb", "root", "sinanisapro");
    }

    public void InsertToMember(Member member){
        try (Connection connection = connectTo()){
            PreparedStatement preparedStatement = connection.prepareStatement(
                    "INSERT INTO member(full_name, Phone_Number, Email) VALUES (?, ?, ?)"
            );
            preparedStatement.setString(1, member.name);
            preparedStatement.setString(2, member.phone_Number);
            preparedStatement.setString(3, member.email);
            preparedStatement.execute();

            System.out.println("succesfully updated");

        }
        catch(SQLException e){
            System.out.println("Could not connect to the database");
        }
    }

    public void InsertToBooks(Books books){
        try {
            Connection connection = connectTo();
            PreparedStatement preparedStatement = connection.prepareStatement(
                    "INSERT INTO books VALUES (?, ?, ?, ?, ?)"
            );
            preparedStatement.setString(1, books.getTitle());
            preparedStatement.setString(2, books.getAuthor());
            preparedStatement.setString(3, books.getISBN());
            preparedStatement.setDate(4, java.sql.Date.valueOf(books.getDate()));
            preparedStatement.setBoolean(5, books.getAvailability());
            preparedStatement.execute();

            System.out.println("succesfully updated");

        }
        catch(SQLException e){
            System.out.println("Could not connect to the database");
        }
    }

    public void updateAvailability(boolean isAvailable, String ISBN) {
        try {
            PreparedStatement preparedStatement = connectTo().prepareStatement(
                    "update books set is_available = ? where ISBN = ?"
            );
            preparedStatement.setBoolean(1, isAvailable);
            preparedStatement.setString(2, ISBN);
            preparedStatement.execute();
            System.out.println("succesfully updated");
        }
        catch(SQLException e){
            System.out.println("Could not update it to the database");
        }
    }

    public void InsertToBorrowed(Borrow borrow){
        try {

            PreparedStatement preparedStatement = connectTo().prepareStatement(
                    "INSERT INTO borrow(book_id, member_id, borrow_date, due_date) VALUES (?, ?, ?, ?)"
            );

            borrow.setDueDate(borrow.getBorrowDate().plusDays(14));

            preparedStatement.setString(1, borrow.getBookID());
            preparedStatement.setInt(2, borrow.getMemberID());
            preparedStatement.setDate(3, java.sql.Date.valueOf(borrow.getBorrowDate()));
            preparedStatement.setDate(4, java.sql.Date.valueOf(borrow.getDueDate()));
            preparedStatement.execute();

            System.out.println("succesfully updated");
        }
        catch(SQLException e){
            System.out.println("Could not connect to the database");
        }
    }

    public void getBooks(){
        try{
            Statement statement = connectTo().createStatement();
            ResultSet resultSet = statement.executeQuery("select * from books");

            while(resultSet.next()){
                String available = "";
                if (resultSet.getInt("is_available") == 1) available = "Available";
                else available = "Not Available";

                System.out.println("Title \t: \t" + resultSet.getString("Title"));
                System.out.println("Author \t: \t" + resultSet.getString("Author"));
                System.out.println("ISBN \t: \t" + resultSet.getString("ISBN"));
                System.out.println("Release Date \t: \t" + resultSet.getDate("Book_Date"));
                System.out.println("Availability \t: \t" + available);

            }
        }
        catch(SQLException e){
            System.out.println("Could not connect to the database");
        }
    }

    public void getMembers(){
        try{
            Statement statement = connectTo().createStatement();
            ResultSet resultSet = statement.executeQuery("select * from member");

            while(resultSet.next()){
                System.out.println("Member Name \t: \t" + resultSet.getString("full_name"));
                System.out.println("MemberID \t: \t" + resultSet.getInt("MemberID"));
                System.out.println("Phone Number \t: \t" + resultSet.getString("Phone_Number"));
                System.out.println("Email \t: \t" + resultSet.getString("Email"));
            }
        }
        catch(SQLException e){
            System.out.println("Could not connect to the database");
        }
    }
}
