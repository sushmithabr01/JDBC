import java.sql.*;
import java.util.Scanner;

public class App7 {
    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/form";
        String username = "root";
        String password = "Admin@123";

        try {
            Connection con = DriverManager.getConnection(url, username, password);
            System.out.println("Database is connected");

            Scanner sc = new Scanner(System.in);

            String q1 = "INSERT INTO bankaccounts VALUES(?,?,?,?)";
            PreparedStatement ps = con.prepareStatement(q1);

            System.out.println("Enter Account ID:");
            int a = sc.nextInt();

            sc.nextLine();

            System.out.println("Enter Customer Name:");
            String b = sc.nextLine();

            System.out.println("Enter Account Type:");
            String c = sc.nextLine();

            System.out.println("Enter Initial Balance:");
            double d = sc.nextDouble();

            ps.setInt(1, a);
            ps.setString(2, b);
            ps.setString(3, c);
            ps.setDouble(4, d);

            ps.executeUpdate();
            System.out.println("Account created successfully");


            String q2 = "SELECT * FROM bankaccounts";
            PreparedStatement ps2 = con.prepareStatement(q2);

            ResultSet rs = ps2.executeQuery();

            System.out.println("All Bank Accounts:");

            while (rs.next()) {
                System.out.println(
                    rs.getInt("account_id") + " " +
                    rs.getString("customer_name") + " " +
                    rs.getString("account_type") + " " +
                    rs.getDouble("balance")
                );
            }


            System.out.println("Enter Account ID to search:");
            int e = sc.nextInt();

            String q3 = "SELECT * FROM bankaccounts WHERE account_id=?";
            PreparedStatement ps3 = con.prepareStatement(q3);

            ps3.setInt(1, e);

            ResultSet rs2 = ps3.executeQuery();

            if (rs2.next()) {
                System.out.println(
                    rs2.getInt("account_id") + " " +
                    rs2.getString("customer_name") + " " +
                    rs2.getString("account_type") + " " +
                    rs2.getDouble("balance")
                );
            } else {
                System.out.println("Account ID does not exist");
            }


            System.out.println("Enter Account ID to deposit money:");
            int f = sc.nextInt();

            System.out.println("Enter deposit amount:");
            double g = sc.nextDouble();

            String q4 = "UPDATE banksaccounts SET balance=balance+? WHERE account_id=?";
            PreparedStatement ps4 = con.prepareStatement(q4);

            ps4.setDouble(1, g);
            ps4.setInt(2, f);

            int count = ps4.executeUpdate();

            if (count > 0 && g > 0) {
                System.out.println("Amount deposited successfully");
            } else {
                System.out.println("Invalid amount or Account ID");
            }


            System.out.println("Enter Account ID to withdraw money:");
            int h = sc.nextInt();

            System.out.println("Enter withdrawal amount:");
            double i = sc.nextDouble();

            String q5 = "SELECT balance FROM bankaccounts WHERE account_id=?";
            PreparedStatement ps5 = con.prepareStatement(q5);

            ps5.setInt(1, h);

            ResultSet rs3 = ps5.executeQuery();

            if (rs3.next()) {

                double balance = rs3.getDouble("balance");

                if (i > 0 && i <= balance) {

                    String q6 = "UPDATE bankaccounts SET balance=balance-? WHERE account_id=?";
                    PreparedStatement ps6 = con.prepareStatement(q6);

                    ps6.setDouble(1, i);
                    ps6.setInt(2, h);

                    ps6.executeUpdate();

                    System.out.println("Amount withdrawn successfully");

                } else {
                    System.out.println("Insufficient balance or invalid amount");
                }

            } else {
                System.out.println("Account ID does not exist");
            }


            System.out.println("Enter Account ID to display updated balance:");
            int j = sc.nextInt();

            String q7 = "SELECT balance FROM bankaccounts WHERE account_id=?";
            PreparedStatement ps7 = con.prepareStatement(q7);

            ps7.setInt(1, j);

            ResultSet rs4 = ps7.executeQuery();

            if (rs4.next()) {
                System.out.println("Updated Balance: " + rs4.getDouble("balance"));
            } else {
                System.out.println("Account ID does not exist");
            }

            con.close();
            sc.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
