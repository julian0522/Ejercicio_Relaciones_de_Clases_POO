package Model;

public class Order {
    private Integer orderNumber;
    private OrderStatus status;
    private OrderItem[] items;

    public Order(Integer orderNumber, OrderStatus status, Integer numItems) {
        this.orderNumber = orderNumber;
        this.status = status;
        this.items = new OrderItem[numItems];
    }

    public Integer getOrderNumber() {
        return orderNumber;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public void addItem(OrderItem item) {
        for (int i = 0; i < items.length; i++) {
            if (items[i] == null) {
                items[i] = item;
                return;
            }
        }
        System.out.println("No se pueden agregar más ítems al pedido.");
    }

    public Double calculateTotal() {
        Double total = 0d;
        for (int i = 0; i < items.length; i++) {
            if (items[i] == null)
                continue;
            total += items[i].calculateSubtotal();
        }
        return total;
    }

    public void displayDetails() {

        System.out.printf("""
                    ------.:: Order Information ::.--------
                    Order Number: %d
                    Status: %s
                        ..:: Order Items ::..
                """, orderNumber, status);

        for (int i = 0; i < items.length; i++) {
            if (items[i] == null)
                continue;
            System.out.printf("- Menu Item: %s Quantity: %d Subtotal: %,.2f%n",
                    items[i].getMenuItem().getName(), items[i].getQuantity(), items[i].calculateSubtotal());
        }
    }
}
