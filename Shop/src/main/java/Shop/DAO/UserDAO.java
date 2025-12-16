package Shop.DAO;


import Shop.Database.Database;
import Shop.JAVA.Product;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UserDAO {

    // Vložení noveho Uživatel do DB
    public void addUser(User user) {
        String sql = "INSERT INTO products (name, email, phone, adres) VALUES (?, ?, ?, ?)";

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, user.getName());
            stmt.setString(2, user.getEmail());
            stmt.setDouble(3, user.getPhone());
            stmt.setString(4, user.getadres());
            int rowsInserted = stmt.executeUpdate();

            if (rowsInserted > 0) {
                try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
                    if (generatedKeys.next()) {
                        int id = generatedKeys.getInt(1);
                        user.setId(id); // uložíme ID do objektu
                        System.out.println("✅ Kniha byla úspěšně vložena s ID " + id);

                    }
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Načtení všech produktu z DB
    public List<Product> loadProductsFromDatabase() {
        List<Product> products = new ArrayList<>();
        String sql = "SELECT id,name,description,price,barcode FROM barcode";

        try (Connection conn = Database.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("title");
                String description = rs.getString("author");
                double price = rs.getDouble("price");
                int barcode = rs.getInt("barcode");
                Product product = new Product(id,name,description,price,barcode);
                products.add(product);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return products;
    }



