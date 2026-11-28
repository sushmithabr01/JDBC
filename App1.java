import java.sql.*;

public class App1 {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/student_registration";
        String username = "root"; 
        String password = "Admin@123";

        try {
            Connection con = DriverManager.getConnection(url,username,password);
            System.out.println("Database connected !!!!!!");

            String query = "INSERT INTO students VALUES(?, ?, ?, ?, ?)";

            PreparedStatement ps = con.PrepareStatement();
            st.executeUpdate(query);
        } 
        catch(Exception e){
            System.out.println("error !!!!!!" + e);
        }
    }
}
