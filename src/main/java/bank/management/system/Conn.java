package bank.management.system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

/** Creates a MySQL connection using environment variables instead of source-code credentials. */
public class Conn {
    public final Connection c;
    public final Statement s;

    public Conn() {
        String url = System.getenv().getOrDefault(
                "DB_URL", "jdbc:mysql://localhost:3306/bankmanagementsystem");
        String user = System.getenv().getOrDefault("DB_USER", "root");
        String password = System.getenv().getOrDefault("DB_PASSWORD", "");

        try {
            c = DriverManager.getConnection(url, user, password);
            s = c.createStatement();
        } catch (SQLException e) {
            throw new IllegalStateException(
                    "Could not connect to MySQL. Check DB_URL, DB_USER, DB_PASSWORD and that MySQL is running.", e);
        }
    }
}
