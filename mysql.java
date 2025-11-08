import java.sql.*;

public class mysql {
    Connection c;
    Statement s;

    public mysql() {
        try {
            // 1️⃣ Load MySQL JDBC driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // 2️⃣ Connect to your database
            // Change "schooldb" to your actual database name
            // Change "root" and "" (empty password) as per your system
            c = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/atm",
                "root",
                "12345"
            );

            // 3️⃣ Create scrollable, read-only statement
            s = c.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_READ_ONLY);

            System.out.println("✅ MySQL Connection Successful!");
        } catch (Exception e) {
            System.out.println("❌ Database Connection Error: " + e.getMessage());
        }
    }
}
