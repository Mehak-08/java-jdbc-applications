import java.sql.*;
import java.util.Scanner;

public class PartB_CRUD_Product {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/jdbc_demo";
        String user = "root";
        String pass = "yourpassword";
        Scanner sc = new Scanner(System.in);

        try (Connection con = DriverManager.getConnection(url, user, pass)) {
            Statement stmt = con.createStatement();
            stmt.executeUpdate("CREATE TABLE IF NOT EXISTS product (id INT AUTO_INCREMENT PRIMARY KEY, name VARCHAR(50), price DOUBLE)");

            while (true) {
                System.out.println("\n--- PRODUCT MENU ---");
                System.out.println("1. Add Product");
                System.out.println("2. View Products");
                System.out.println("3. Update Product");
                System.out.println("4. Delete Product");
                System.out.println("5. Exit");
                System.out.print("Enter choice: ");
                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        sc.nextLine();
                        System.out.print("Enter name: ");
                        String name = sc.nextLine();
                        System.out.print("Enter price: ");
                        double price = sc.nextDouble();

                        String insert = "INSERT INTO product (name, price) VALUES (?, ?)";
                        PreparedStatement psInsert = con.prepareStatement(insert);
                        psInsert.setString(1, name);
                        psInsert.setDouble(2, price);
                        psInsert.executeUpdate();
                        System.out.println("Product added!");
                        break;

                    case 2:
                        ResultSet rs = stmt.executeQuery("SELECT * FROM product");
                        System.out.println("Product List:");
                        while (rs.next()) {
                            System.out.println(rs.getInt("id") + " | " + rs.getString("name") + " | " + rs.getDouble("price"));
                        }
                        break;

                    case 3:
                        System.out.print("Enter product ID to update: ");
                        int idu = sc.nextInt();
                        System.out.print("Enter new price: ");
                        double newPrice = sc.nextDouble();

                        String update = "UPDATE product SET price=? WHERE id=?";
                        PreparedStatement psUpdate = con.prepareStatement(update);
                        psUpdate.setDouble(1, newPrice);
                        psUpdate.setInt(2, idu);
                        psUpdate.executeUpdate();
                        System.out.println("Product updated!");
                        break;

                    case 4:
                        System.out.print("Enter product ID to delete: ");
                        int idd = sc.nextInt();
                        String delete = "DELETE FROM product WHERE id=?";
                        PreparedStatement psDelete = con.prepareStatement(delete);
                        psDelete.setInt(1, idd);
                        psDelete.executeUpdate();
                        System.out.println("Product deleted!");
                        break;

                    case 5:
                        System.out.println("Exiting...");
                        System.exit(0);
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
