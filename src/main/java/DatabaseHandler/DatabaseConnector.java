package DatabaseHandler;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class DatabaseConnector {
    
        private static final String URL =
        "jdbc:mysql://localhost:3306/student_accounts";

    private static final String USER = "root";
    private static final String PASSWORD = "andrew";

    public static Connection getConnection() {

        // Identify the method that called getConnection()
        StackTraceElement caller = Thread.currentThread()
            .getStackTrace()[2];

        System.out.println(
            "Database connection requested by: "
            + caller.getClassName()
            + "."
            + caller.getMethodName()
            + ")"
        );

        try {
            Connection conn = DriverManager.getConnection(
                URL, USER, PASSWORD
            );

            System.out.println("Connected to MySQL!");

            return conn;

        } catch (SQLException e) {
            System.out.println("Connection Failed!");
            e.printStackTrace();
            return null;
        }
    }
    
}
