public class Customer extends User{
    private double walletBalance;
    private ShoppingCart shoppingCart;




    public Customer(String name, double walletBalance){
        super(name);
        this.walletBalance = walletBalance;
        shoppingCart = new ShoppingCart(10);
    }
    public Customer(){
        this("Unknown",0);
    }

    void addFunds(double funds){
        if (funds <= 0 ){
            System.out.println("Deposit must be positive.");
            return;
        }
        this.walletBalance += funds;
    }

    @Override
    public String getRole(){
        return "Customer";
    }

    @Override
    public String toString(){
        return super.toString() + "Wallet Balance: " + walletBalance;
    }


    public ShoppingCart getShoppingCart() {
        return shoppingCart;
    }

    public void addToCart(Product product){
        shoppingCart.addProduct(product);
    }

    public boolean addToCart(Product product, int quantity){
        return shoppingCart.addProduct(product, quantity);
    }

    public double getWalletBalance() {
        return walletBalance;
    }
}
