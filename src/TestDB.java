import java.sql.Connection;
import java.sql.DriverManager;

public class TestDB {
    public static void main(String[] args) throws Exception {

        Connection con = DriverManager.getConnection(
            "jdbc:mysql://localhost:3306/chat_system",
            "root",
            "Jun@id"
        );

        System.out.println("Connected Successfully!");

        con.close();
    }
}