package Model;

public class Menu {
    private String name;
    private MenuItem[] items; // Relacion de (AGREGACION)

    public Menu(String name, MenuItem[] items) {
        this.name = name;
        this.items = items;
    }

    public String getName() {
        return name;
    }

    public MenuItem[] getItems() {
        return items;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void displayItems() {
        System.out.println("-----.:: Menu Items ::.-------");
        for (int i = 0; i < items.length; i++) {
            if (items[i] == null)
                continue;
            System.out.printf("""
                    Name: %s
                    Price: %,.2f
                    """, items[i].getName(), items[i].getPrice());
        }
    }

    public MenuItem findItem(String itemName) {
        for (int i = 0; i < items.length; i++) {
            if (items[i] != null && items[i].getName().equalsIgnoreCase(itemName)) {
                return items[i];
            }
        }
        return null;
    }
}
