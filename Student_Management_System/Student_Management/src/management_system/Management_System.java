
package management_system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class Management_System {

   public static Connection getConnection() {
        try {
            String url = "jdbc:mysql://localhost:3306/authenticate"; 
            String user = "root";
            String password = "root"; // 
            return DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static void main(String[] args) {
       Connection conn = getConnection();
        if (conn != null) {
            System.out.println("Connection successful!");
        } else {
            System.out.println("Connection failed.");
        }
    }
}

    
    

