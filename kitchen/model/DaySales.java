public class DaySales {
    
    private int billCount;
    private double total;

    public DaySales() {
        this.billCount = 0;
        this.total = 0.0;
    }

    public synchronized void addBill(double amount) {
        billCount++;
        total += amount;
    }

    public synchronized int getBillCount() {
        return billCount;
    }

    public synchronized double getTotal() {
        return total;
    }
    public static void main(String[] args) {
        DaySales sales = new DaySales();
        sales.addBill(100.0);
        sales.addBill(200.0);
        
        System.out.println("Total bills: " + sales.getBillCount());
        System.out.println("Day total: Rs. " + sales.getTotal());
    }
    
}



