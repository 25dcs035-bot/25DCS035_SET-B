
public class DineInCounter extends Counter {
    public DineInCounter(String[] items, DaySales sales) {
        super(items, sales);
        this.name = "Dine-in counter";
    }
    public static void main(String[] args) {
        String[] dineItems = {"Pizza", "Soup", "Sushi", "Pasta"};
        DaySales sales = new DaySales();
        DineInCounter dineInCounter = new DineInCounter(dineItems, sales);
        
        System.out.println("Counter Name: " + dineInCounter.getName());
        System.out.println("Items: " + String.join(", ", dineInCounter.getItems()));
    }
}

