package Model;

/**
 * Representa un ítem dentro de una orden de pedido, asociado a un elemento del
 * menú.
 * La relación con MenuItem es de tipo asociación, ya que OrderItem utiliza un
 * MenuItem
 * existente pero no es responsable de su creación ni de su destrucción.
 */
public class OrderItem {
    private Integer quantity;
    private MenuItem menuItem;

    public OrderItem(Integer quantity, MenuItem menuItem) {
        this.quantity = quantity;
        this.menuItem = menuItem;
    }

    public MenuItem getMenuItem() {
        return menuItem;
    }

    public Integer getQuantity() {
        return quantity;
    }

    /**
     * Calcula el subtotal (precio unitario x cantidad).
     * Si no hay MenuItem o su precio es 0, retorna 0.
     * 
     * @return Subtotal calculado para este OrderItem.
     */
    public Double calculateSubtotal() {
        if (menuItem == null || menuItem.getPrice() == 0)
            return 0d;
        return menuItem.getPrice() * quantity;
    }
}
