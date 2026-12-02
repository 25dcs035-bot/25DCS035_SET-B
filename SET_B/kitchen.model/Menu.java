//import kitchen.model.*;
//package kitchen.app;

final public class Menu {
    private String[] menu;

    private Menu() {
        this.menu = new String[] 
        {
            "Pizza", "Soup", "Sushi", "Pasta", "Burger" 
         };
    }
    public static void main(String[] args) {
        Menu menu = new Menu();
        for (String item : menu.menu) {
            System.out.println(item);
        }
        switch(item) {
            case "pizza" -> "300";
            case "soup" -> "150";
            case "pasta" -> "250";
        }
    }

}


