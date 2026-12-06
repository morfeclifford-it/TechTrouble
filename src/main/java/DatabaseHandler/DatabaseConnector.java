
package DatabaseHandler;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import io.github.cdimascio.dotenv.Dotenv;

public class DatabaseConnector {

    private static final Dotenv dotenv = Dotenv.configure()
            .directory(System.getProperty("user.dir"))
            .ignoreIfMissing()
            .load();

    private static final String URL = dotenv.get("DB_URL");
    private static final String USER = dotenv.get("DB_USERNAME");
    private static final String PASSWORD = dotenv.get("DB_PASSWORD");

    public static Connection getConnection() throws SQLException {

        System.out.println("Working Directory: "
                + System.getProperty("user.dir"));

        System.out.println("Database URL: " + URL);

        if (URL == null || URL.isBlank()) {
            throw new SQLException("DB_URL is missing.");
        }

        if (USER == null || PASSWORD == null) {
            throw new SQLException(
                    "DB_USERNAME or DB_PASSWORD is missing."
            );
        }
        if (URL == null || URL.isBlank()) {
            throw new SQLException("DB_URL is missing.");
        }

       if (USER == null || USER.isBlank()) {
           throw new SQLException("DB_USERNAME is missing.");
        }

       if (PASSWORD == null) {
           throw new SQLException("DB_PASSWORD is missing.");
        }

        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}
