package Model;
/*
 * Clase que representa un restaurante.
 * Contiene información como el nombre, dirección, mesas, empleados y el menú del restaurante.
 * 
 * Relaciones:
 * - Agregación con la clase Table[]: el restaurante tiene varias mesas, pero estas pueden existir independientemente.
 * - Agregación con la clase Employee[]: el restaurante tiene varios empleados, pero pueden existir sin el restaurante.
 * - Agregación con la clase Menu: el menú es parte del restaurante, pero puede ser compartido o gestionado externamente.
 */

public class Restaurant {
    private String name;
    private String address;
    private Table[] tables;
    private Employee[] employees;
    private Menu menu;

    public Restaurant(String name, String address, Table[] tables, Employee[] employees, Menu menu) {
        this.name = name;
        this.address = address;
        this.tables = tables;
        this.employees = employees;
        this.menu = menu;
    }

    // Métodos getter
    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public Table[] getTables() {
        return tables;
    }

    public Employee[] getEmployees() {
        return employees;
    }

    public Menu getMenu() {
        return menu;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    /*
     * Muestra los ítems del menú usando el método displayItems del objeto Menu.
     */
    public void displayMenu() {
        menu.displayItems();
    }

    /**
     * Busca una mesa por su número en el arreglo de mesas.
     * 
     * @param tableNumber Número de la mesa a buscar
     * @return Objeto Table si se encuentra; null si no
     */
    public Table findTable(int tableNumber) {
        for (var i = 0; i < tables.length; i++) {
            if (tables[i] != null && tables[i].getTableNumber() == tableNumber) {
                return tables[i];
            }
        }
        return null;
    }
}
