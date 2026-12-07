package DatabaseHandler;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.ArrayList;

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

    public static boolean submitReport(
            String email,
            String studentName,
            String dateReported,
            String location,
            String computerNumber,
            String problemDescription) {

        String insertSQL = "INSERT INTO reports "
                + "(email, student_name, date_reported, location, computer_number, problem_description) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        String updateSQL = "UPDATE users SET "
                + "my_reports = my_reports + 1, "
                + "pending = pending + 1 "
                + "WHERE email = ?";

        try (Connection conn = DatabaseConnector.getConnection()) {

            conn.setAutoCommit(false);

            try (
                PreparedStatement insertStmt = conn.prepareStatement(insertSQL);
                PreparedStatement updateStmt = conn.prepareStatement(updateSQL)
            ) {

                // Insert report
                insertStmt.setString(1, email);
                insertStmt.setString(2, studentName);
                insertStmt.setString(3, dateReported);
                insertStmt.setString(4, location);
                insertStmt.setString(5, computerNumber);
                insertStmt.setString(6, problemDescription);

                insertStmt.executeUpdate();

                // Increment user counters
                updateStmt.setString(1, email);

                int updated = updateStmt.executeUpdate();

                if (updated == 0) {
                    throw new SQLException("User account not found.");
                }

                conn.commit();
                return true;

            } catch (SQLException e) {

                conn.rollback();
                e.printStackTrace();
                return false;

            } finally {
                conn.setAutoCommit(true);
            }

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    private static int getTotalCount(String column) {

        String sql = "SELECT COALESCE(SUM(" + column + "), 0) AS total FROM users";

        try (Connection conn = DatabaseConnector.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            if (rs.next()) {
                return rs.getInt("total");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return 0;
    }

    public static int getTotalReports() {
        return getTotalCount("my_reports");
    }

    public static int getTotalPending() {
        return getTotalCount("pending");
    }

    public static int getTotalInProgress() {
        return getTotalCount("in_progress");
    }

    public static int getTotalResolved() {
        return getTotalCount("resolved");
    }
public static ArrayList<ReportData> getRecentReports() {

    ArrayList<ReportData> reports = new ArrayList<>();

    String sql = "SELECT report_id, student_name, date_reported, location, computer_number, problem_description, status "
               + "FROM reports "
               + "ORDER BY report_id DESC "
               + "LIMIT 3";

    try (Connection conn = DatabaseConnector.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {

        while (rs.next()) {

            ReportData report = new ReportData(
                    rs.getInt("report_id"),
                    rs.getString("student_name"),
                    rs.getString("computer_number"),
                    rs.getString("location"),
                    rs.getString("date_reported"),
                    rs.getString("status"),
                    rs.getString("problem_description")
            );

            reports.add(report);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return reports;
}

public static ArrayList<ReportData> getProblemDesc() {

    ArrayList<ReportData> reports = new ArrayList<>();

    String sql = "SELECT report_id, student_name, date_reported, problem_description, location, "
               + "computer_number, status "
               + "FROM reports "
               + "ORDER BY report_id DESC";

    try (Connection conn = DatabaseConnector.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {

        while (rs.next()) {

            ReportData report = new ReportData(
                    rs.getInt("report_id"),
                    rs.getString("student_name"),
                    rs.getString("location"),
                    rs.getString("date_reported"),
                    rs.getString("computer_number"),
                    rs.getString("status"),
                    rs.getString("problem_description")
            );

            reports.add(report);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return reports;
}

public static ArrayList<ReportData> getAllReports() {

    ArrayList<ReportData> reports = new ArrayList<>();

    String sql = "SELECT report_id, student_name, location, "
               + "computer_number, problem_description, date_reported, status "
               + "FROM reports "
               + "ORDER BY report_id DESC";

    try (Connection conn = DatabaseConnector.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {

        while (rs.next()) {

            ReportData report = new ReportData(
                    rs.getInt("report_id"),
                    rs.getString("student_name"),
                    rs.getString("computer_number"),
                    rs.getString("location"),
                    rs.getString("date_reported"),
                    rs.getString("status"),
                    rs.getString("problem_description")
            );

            reports.add(report);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return reports;
}

public static ArrayList<ReportData> getReportsByStatus(String status) {

    ArrayList<ReportData> reports = new ArrayList<>();

    boolean getAll = status == null
            || status.equalsIgnoreCase("ALL");

    String sql = "SELECT report_id, student_name, location, "
               + "computer_number, problem_description, date_reported, status FROM reports";

    if (!getAll) {
        sql += " WHERE LOWER(TRIM(status)) = LOWER(TRIM(?))";
    }

    sql += " ORDER BY report_id DESC";

    try (Connection conn = DatabaseConnector.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql)) {

        if (!getAll) {
            stmt.setString(1, status);
        }

        try (ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {

                ReportData report = new ReportData(
                    rs.getInt("report_id"),
                    rs.getString("student_name"),
                    rs.getString("computer_number"),
                    rs.getString("location"),
                    rs.getString("date_reported"),
                    rs.getString("status"),
                    rs.getString("problem_description")
                );

                reports.add(report);
            }
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return reports;
}


public static ArrayList<UserData> getAllUsers() {

    ArrayList<UserData> users = new ArrayList<>();

    String sql = "SELECT username, email FROM users "
               + "ORDER BY username ASC";

    try (Connection conn = DatabaseConnector.getConnection();
         PreparedStatement stmt = conn.prepareStatement(sql);
         ResultSet rs = stmt.executeQuery()) {

        while (rs.next()) {

            UserData user = new UserData(
                    rs.getString("username"),
                    rs.getString("email")
            );

            users.add(user);
        }

    } catch (SQLException e) {
        e.printStackTrace();
    }

    return users;
}

}
