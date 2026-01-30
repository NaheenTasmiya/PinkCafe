package pinkcafe;


import java.util.List;

// DAO interface for cafe operations
interface CafeDAO {

    List<MenuDTO> getMenu();

    void addMenuItem(MenuDTO item);

    void removeMenuItem(int id);

    void saveOrder(OrderDTO order);

    List<OrderDTO> getOrders();
}
