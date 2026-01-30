package pinkcafe;

import java.util.Scanner;

class CafeService {

    CafeDAO dao = new CafeDAOImpl();

    void showMenu() {
        System.out.println("\n☕ CAFÉ MENU ☕");
        for (MenuDTO m : dao.getMenu()) {
            System.out.println(
                m.id + ". " + m.itemName + " - ₹" + m.price
            );
        }
    }

    void addMenuItem(Scanner sc) {
        System.out.print("Item name: ");
        String name = sc.nextLine();
        System.out.print("Price: ");
        double price = sc.nextDouble();
        sc.nextLine();

        dao.addMenuItem(new MenuDTO(0, name, price));
    }

    void removeMenuItem(Scanner sc) {
        System.out.print("Enter Menu No to remove: ");
        int id = sc.nextInt();
        sc.nextLine();
        dao.removeMenuItem(id);
    }

    void placeOrder(Scanner sc) {
        showMenu();

        System.out.print("Choose item no: ");
        int id = sc.nextInt();
        System.out.print("Quantity: ");
        int qty = sc.nextInt();
        sc.nextLine();

        for (MenuDTO m : dao.getMenu()) {
            if (m.id == id) {
                double total = m.price * qty;
                dao.saveOrder(new OrderDTO(m.itemName, qty, total));
                System.out.println(
                    "💖 Order placed! Total: ₹" + total
                );
                return;
            }
        }
        System.out.println("Item not found.");
    }

    void showOrders() {
        System.out.println("\n🧾 ORDER HISTORY 🧾");
        for (OrderDTO o : dao.getOrders()) {
            System.out.println(
                o.itemName + " | Qty: " + o.quantity +
                " | Total: ₹" + o.totalPrice
            );
        }
    }
}

