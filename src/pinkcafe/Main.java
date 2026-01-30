package pinkcafe;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        CafeService service = new CafeService();

        while (true) {
            System.out.println("\n🌸 PINK CAFÉ 🌸");
            System.out.println("1. View Menu");
            System.out.println("2. Add Menu Item");
            System.out.println("3. Remove Menu Item");
            System.out.println("4. Place Order");
            System.out.println("5. View Orders");
            System.out.println("6. Exit");

            System.out.print("Choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1 -> service.showMenu();
                case 2 -> service.addMenuItem(sc);
                case 3 -> service.removeMenuItem(sc);
                case 4 -> service.placeOrder(sc);
                case 5 -> service.showOrders();
                case 6 -> {
                    System.out.println(
                        "\n☕ Thanks for visiting Pink Café! Come back soon 💕"
                    );
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice!");
            }
        }
    }
}

