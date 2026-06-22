
package movie;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBconnection {
	public static Connection getConnection() {
		Connection con=null;
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");

            con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/movie_db",
                    "root",
                    "strangerknows@042");
            
            System.out.println("Database Connected Successfully");
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		
	
	return con;
}
}
