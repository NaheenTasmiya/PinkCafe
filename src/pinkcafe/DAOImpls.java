package pinkcafe;

import java.sql.*;
import java.util.*;

class CafeDAOImpl implements CafeDAO {

    public List<MenuDTO> getMenu() {
        List<MenuDTO> list = new ArrayList<>();
        try {
            Connection con = DBConnection.getConnection();
            ResultSet rs =
                con.createStatement().executeQuery("SELECT * FROM menu");

            while (rs.next()) {
                list.add(new MenuDTO(
                    rs.getInt("id"),
                    rs.getString("item_name"),
                    rs.getDouble("price")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    public void addMenuItem(MenuDTO item) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO menu(item_name,price) VALUES (?,?)",
                Statement.RETURN_GENERATED_KEYS
            );

            ps.setString(1, item.itemName);
            ps.setDouble(2, item.price);
            ps.executeUpdate();

            ResultSet rs = ps.getGeneratedKeys();
            if (rs.next()) {
                System.out.println(
                    "☕ Item added at Menu No: " + rs.getInt(1)
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void removeMenuItem(int id) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps =
                con.prepareStatement("DELETE FROM menu WHERE id=?");
            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("🗑️ Menu item removed.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void saveOrder(OrderDTO order) {
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO orders(item_name,quantity,total_price) VALUES (?,?,?)"
            );

            ps.setString(1, order.itemName);
            ps.setInt(2, order.quantity);
            ps.setDouble(3, order.totalPrice);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public List<OrderDTO> getOrders() {
        List<OrderDTO> list = new ArrayList<>();
        try {
            Connection con = DBConnection.getConnection();
            ResultSet rs =
                con.createStatement().executeQuery("SELECT * FROM orders");

            while (rs.next()) {
                list.add(new OrderDTO(
                    rs.getString("item_name"),
                    rs.getInt("quantity"),
                    rs.getDouble("total_price")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }
}
