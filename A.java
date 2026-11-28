import java.sql.*;
public class A {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/product_inventory";
        String username = "root"; 
        String password = "Admin@123";

        try {
            Connection con = DriverManager.getConnection(url,username,password);
            System.out.println("Database connected !!!!!!");

            String query = "INSERT INTO products VALUES(101, 'kalyan', 'Banglore', 50000, 'IT')";

            Statement st = con.createStatement();
            st.executeUpdate(query);
        } 
        catch(Exception e){
            System.out.println("error !!!!!!" + e);
        }
    }
}
