
public class ItemUnavailableException extends Exception {
    public ItemUnavailableException(String message) {
        super(message);
    }
 public static void main(String[] args) {
        try {
            throw new ItemUnavailableException("Item is unavailable.");
        } catch (ItemUnavailableException e) {
            System.out.println(e.getMessage());
        }
    }
}
