import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    static Connection con;

    public static Connection getConnection() {
        try {
            // Load MySQL Driver (optional in new versions, but safe)
           Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to DB (change user/password if needed)
            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/inventorydb", "root", "");

            System.out.println("✅ Database Connected Successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }
}
