class Menu{
    String name;
    double price;
    String category;
    static int totalMenu;

    public Menu(String namaMenu, int harga, String kategori){
        this.name = namaMenu;
        this.price = harga;
        this.category = kategori;
        totalMenu++;
    }

    public void showMenu(){
        System.out.println();
        System.out.println("Name     : " + name);
        System.out.println("Price    : Rp" + price);
        System.out.println("Category : " + category);
    }
    
    public double discount(double percentage){
        return price - (price * percentage / 100);
    }

    public double changePrice(double newPrice){
        return price = newPrice;
    }
}

class Order{
    int orderId;
    String customerName;
    Menu menu;
    int quantity;

    public Order(int idPesanan, String namaPelanggan, Menu menu, int kuantitas){
        this.orderId = idPesanan;
        this.customerName = namaPelanggan;
        this.menu = menu;
        this.quantity = kuantitas;
        orderId++;
    }

    public double calculateTotal(double harga, int kuantitas){
        return harga*kuantitas;
    }

    public void showOrder(){
        System.out.println();
        System.out.println("Nama Pelanggan  : " + customerName);
        System.out.println("Menu            : " + menu.name);
        System.out.println("Jumlah          : " + quantity);
        System.out.println("Total Bayar     : Rp" + calculateTotal(menu.price, quantity));
    }
}

public class Cafe_Ordering_System{
    public static void main(String[] args) {

        Menu menu1 = new Menu("Espresso", 20000, "Beverage");
        Menu menu2 = new Menu("Croissant", 25000, "Food");
        Menu menu3 = new Menu("Matcha", 22000, "Beverage");
        Menu menu4 = new Menu("Sandwich", 30000, "Food");

        System.out.println("=== CAFE MENU ===");
        menu1.showMenu();
        menu2.showMenu();
        menu3.showMenu();
        menu4.showMenu();
        
        System.out.println();

        System.out.println("=== AFTER UPDATE ===");
        
        System.out.println(menu1.name);
        System.out.println("Original Price : Rp" + menu1.price);
        System.out.println("Discount 10%   : Rp" + menu1.discount(10));
        System.out.println();
        
        System.out.println(menu2.name);
        System.out.println("New Price      : Rp" + menu2.changePrice(28000));
        
        System.out.println();
        System.out.println("Total Menu  : " + Menu.totalMenu);
        System.out.println();

        Order order1 = new Order(1, "Key", menu1, 2);

        System.out.println("=== ORDER ===");
        order1.showOrder();

    }
}