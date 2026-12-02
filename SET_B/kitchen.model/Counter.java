abstract class Counter implements Runnable {
    private String name;
    private String[] items;
    private DaySales sales;

    private int bills;
    private int rejected;
    private int amount;

     Counter(String name, String[] items, DaySales sales) {
        this.name = name;
        this.items = items;
        this.sales = sales;
        this.bills = 0;
        this.rejected = 0;
        this.amount = 0;
    }
 abstract  synchronized extraCharge();

    public String getName() {
        return name;
    }

    public int getBills() {
        return bills;
    }

    public int getRejected() {
        return rejected;
    }

    public int getAmount() {
        return amount;
    }
}

