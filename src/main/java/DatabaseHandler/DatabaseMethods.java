package DatabaseHandler;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;

public class DatabaseMethods {
 public static boolean registerUser(
        String username,
        String email,
        String password
    ) {

        String sql = "INSERT INTO users "
                + "(username, email, password, my_reports, in_progress, pending, resolved) "
                + "VALUES (?, ?, ?, 0, 0, 0, 0)";

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);
            stmt.setString(2, email);
            stmt.setString(3, password);

            stmt.executeUpdate();

            return true;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean loginUser(
        String email,
        String password
    ) {

        String sql = "SELECT * FROM users WHERE email = ? AND password = ?";

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();

            return rs.next();

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public static String getUsername(String email) {

        String sql = "SELECT username FROM users WHERE email = ?";

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getString("username");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    public static int getReports(String email) {
        return getUserCount(email, "my_reports");
    }

    public static int getProgress(String email) {
        return getUserCount(email, "in_progress");
    }

    public static int getPending(String email) {
        return getUserCount(email, "pending");
    }

    public static int getResolved(String email) {
        return getUserCount(email, "resolved");
    }

    private static int getUserCount(String email, String column) {

        String sql = "SELECT " + column + " FROM users WHERE email = ?";

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return rs.getInt(column);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }
    
public static boolean incrementReports(String email) {
    return incrementCount(email, "my_reports");
}

public static boolean incrementPending(String email) {
    return incrementCount(email, "pending");
}

public static boolean incrementResolved(String email) {
    return incrementCount(email, "resolved");
}

private static boolean incrementCount(String email, String column) {

    String sql = "UPDATE users SET " + column + " = " + column + " + 1 WHERE email = ?";

    try (Connection conn = DatabaseConnector.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        stmt.setString(1, email);
        return stmt.executeUpdate() > 0;

    } catch (SQLException e) {
        e.printStackTrace();
        return false;
        }
    }
}
