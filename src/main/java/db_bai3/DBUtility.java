package db_bai3;

import java.sql.*;

public class DBUtility {
    public static Connection openConnection() {
        Connection con = null;
        try {
            Class.forName("org.postgresql.Driver");
            con = DriverManager.getConnection("jdbc:postgresql://localhost:5432/bai3", "postgres", "1");
        } catch(Exception e) {
            e.printStackTrace();
        }
        return con;
    }
    public static void closeConnection(
            ResultSet rs,
            PreparedStatement pstmt,
            Connection con ) {
        try {
            if(rs != null) {
                rs.close();
            }
            if(pstmt != null) {
                pstmt.close();
            }
            if(con != null) {
                con.close();
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
    }
}
