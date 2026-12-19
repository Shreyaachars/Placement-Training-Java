package mav.batch;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Connecting {
    public static Connection getConnect(){
        Connection connection =null;
        try{
            connection=DriverManager.getConnection("jdbc:mysql://localhost:3306/nitte",
            "root",
            "Mysqlshreya@1"
        );
            
        }catch(SQLException se){}
        return connection;

    }
}
