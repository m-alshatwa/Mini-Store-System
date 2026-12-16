import java.util.Scanner;

public class QuickCartApp {
    private static Scanner scanner = new Scanner(System.in);
    private static Inventory inventory = new Inventory(20);
    private static User users[] = new User[10];
    private static int userCount = 0;


    public static void main(String[] args) {
        seedData();
        System.out.println("=== Welcome to QuickCart ===");
        boolean running = true;
        while (running){
            int insertion =readInt("Enter your user ID (0 to exit) > ");
            if (insertion == 0){
                running = false;
                System.out.println("Goodbye!");
            }
            else {
                User user = findUser(insertion);
                if(user == null){
                    System.out.println("No user with ID " + insertion + ".");
                } else if (user instanceof Customer) {
                    customerMenu((Customer) user);
                }else {
                    System.out.println("The " + user.getRole() + " portal is not available yet.");
                }

            }
        }
    }

    public static void seedData(){
        inventory.addProduct(new Electronics("Desk Fan", 120, 45, 12));
        inventory.addProduct(new Smartphone("Galaxy S24", 3500, 10, 24, "Android", 256));
        inventory.addProduct(new Clothing("Cotton T-Shirt", 85, 100, "M", "Cotton"));
        inventory.addProduct(new Grocery("Rice Bag", 45, 60, 10.0));
        inventory.addProduct(new DairyProduct("Fresh Milk", 8, 30, 1.0, "2026-12-20", true));


        users[userCount++] = new Customer("Khalid", 1500.0);
        users[userCount++] = new Customer("Sara", 2000.0);
        users[userCount++] = new Employee("Ahmed", 8500.0);
        users[userCount++] = new BusinessCustomerRepresentative("Mona", "TechCorp", "TX-7781", 50000.0);

    }

    private static User findUser(int id) {
        for (int i = 0; i < userCount; i++) {
            if (users[i] != null && users[i].getId() == id) {
                return users[i];
            }
        }
        return null;
    }

    static int readInt(String prompt){
        System.out.print(prompt);
        return Integer.parseInt(scanner.nextLine().trim());
    }

    static double readDouble(String prompt){
        System.out.print(prompt);
        return Double.parseDouble(scanner.nextLine().trim());
    }

    public static void customerMenu(Customer cst){
        System.out.println("Welcome, " + cst.getName() + "!");
        System.out.println("1. Browse catalog 2. Add to cart 3. Remove from cart");
        System.out.println("4. View cart 5. Installment preview 6. Add funds 0. Logout");

        int insertion = 1;
        while (insertion != 0){
            insertion = readInt("Choose an option > ");
            switch (insertion){
                case 1: break;
                case 2:
                    Product pro = inventory.findById(readInt("Product ID > "));
                    int n =  readInt("Quantity > ");
                    if(cst.addToCart(pro,n)){
                        System.out.println("Added " + n + " x " + pro.getName() + " to your cart.");
                    }
                    break;
                case 3:
                    cst.getShoppingCart().removeAt(readInt("Item position to remove > "));
                    break;
                case 4:
                    cst.getShoppingCart().printCart();
                    break;
                case 5:
                    int months = readInt( "Number of months > ");
                    if (months <= 0) {
                        System.out.println("Number of months must be at least 1.");
                    } else {
                        int payment = (int) cst.getShoppingCart().calculateSubtotal() / months;
                        System.out.println("Pay " + payment + " SAR per month for " + months + " months.");
                    }
                    break;
                case 6:
                    double amount = readDouble("Amount to add or repay > ");
                    cst.addFunds(amount);
                    System.out.println("New balance: " + cst.getWalletBalance() + " SAR");
                    break;

                case 0:
                    System.out.println("Logged out.");
                    break;

                default: System.out.println("Unknown option.");
            }
        }
    }



}
