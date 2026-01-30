package pinkcafe;


//Menu item DTO
class MenuDTO {

 int id;
 String itemName;
 double price;

 MenuDTO(int id, String itemName, double price) {
     this.id = id;
     this.itemName = itemName;
     this.price = price;
 }
}

//Order DTO
class OrderDTO {

 String itemName;
 int quantity;
 double totalPrice;

 OrderDTO(String itemName, int quantity, double totalPrice) {
     this.itemName = itemName;
     this.quantity = quantity;
     this.totalPrice = totalPrice;
 }
}
