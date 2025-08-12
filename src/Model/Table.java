package Model;

public class Table {
    private Integer tableNumber;
    private Integer capacity;
    private boolean isOcupied;
    private Order currentOrder; // Relacion de (Asociacion)

    public Table(Integer tableNumber, Integer capacity) {
        this.tableNumber = tableNumber;
        this.capacity = capacity;
        isOcupied = false;
    }

    public Integer getTableNumber() {
        return tableNumber;
    }

    public Integer getCapacity() {
        return capacity;
    }

    public boolean isOccupied() {
        return isOcupied;
    }

    public void setOccupied(boolean isOcupied) {
        this.isOcupied = isOcupied;
    }

    public void assignOrder(Order order) {
        this.currentOrder = order;
        this.isOcupied = true;
    }

    public void clearTable() {
        this.currentOrder = null;
        this.isOcupied = false;
    }

    public Order getCurrentOrder() {
        return currentOrder;
    }
}
