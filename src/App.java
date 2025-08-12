import Model.Employee;
import Model.Menu;
import Model.MenuItem;
import Model.Order;
import Model.OrderItem;
import Model.Restaurant;
import Model.Table;
import Model.OrderStatus;

public class App {
    public static void main(String[] args) throws Exception {

        // Creamos varios objetos de tipo MenuItem
        var menuItems = new MenuItem[4];
        menuItems[0] = new MenuItem("Bandeja Paisa", 25_000d);
        menuItems[1] = new MenuItem("Sancocho", 15_500d);
        menuItems[2] = new MenuItem("Frijolada", 20_300d);
        menuItems[3] = new MenuItem("Chuleta Cerdo", 34_500d);

        // Creamos un objeto de tipo Menu
        var menu = new Menu("Menu Colombiano", menuItems);

        // 3. Crear un array de objetos Table y usarlo para crear un objeto Restaurant
        var tables = new Table[4];
        tables[0] = new Table(1, 4);
        tables[0] = new Table(2, 2);
        tables[0] = new Table(3, 6);
        tables[0] = new Table(4, 10);

        // 4. Crear un array de objetos Employee y usarlo para crear el objeto
        // Restaurant
        var employees = new Employee[2];
        employees[0] = new Employee("Julian");
        employees[1] = new Employee("Maria");

        // 5. Crear objeto Restaurant con el menú, las mesas y los empleados
        var restaurant = new Restaurant("La fonda de doña Florinda", "Ibague", tables, employees, menu);

        // 6. Llamar a restaurant.displayMenu()
        restaurant.displayMenu();

        // 7. Crear un objeto Order con tamaño máximo de ítems (ej. 5)
        var order1 = new Order(1, OrderStatus.IN_PROGRESS, 4);

        // 8. Buscar MenuItems en el menú y crear objetos OrderItem
        MenuItem foundItem1 = menu.findItem("sancocho");
        MenuItem foundItem2 = menu.findItem("frijolada");

        if (foundItem1 != null) {
            OrderItem orderItem1 = new OrderItem(3, foundItem1); // 2 pizzas
            order1.addItem(orderItem1);
        }

        if (foundItem2 != null) {
            OrderItem orderItem2 = new OrderItem(3, foundItem2); // 3 gaseosas
            order1.addItem(orderItem2);
        }

        // 9. Buscar una mesa en el restaurante y asignarle el pedido
        Table assignedTable = restaurant.findTable(2);
        if (assignedTable != null) {
            assignedTable.assignOrder(order1);
        }

        // 10. Llamar a order.displayDetails() y order.calculateTotal()
        System.out.println("\n--- Detalles del pedido ---");
        order1.displayDetails();
        System.out.printf("Total a pagar: $ %,.2f", order1.calculateTotal());

    }
}
