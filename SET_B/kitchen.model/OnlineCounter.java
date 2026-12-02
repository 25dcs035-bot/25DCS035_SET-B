public class OnlineCounter extends Counter {
    private int onlineSalesCount;

    public OnlineCounter(String[] items, DaySales sales) {
        super("Online Counter", items, sales);
        this.onlineSalesCount = 0;
    }
}
