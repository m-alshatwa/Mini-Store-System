public class ShoppingCart {
    private Product[] items;
    private int itemCount = 0;

    ShoppingCart(int capacity){
        items = new Product[capacity];
    }

    boolean addProduct(Product product){
        if (itemCount == items.length){
            System.out.println("Cart is full. Cannot add " + product.getName() + ".");
            return false;
        }
        items[itemCount++] = product;
        return true;
    }

    boolean addProduct(Product product, int quantity){
        if (itemCount + quantity > items.length){
            System.out.println("Cart is full. Cannot add " + quantity + " x " + product.getName() + ".");
            return false;
        }
        for (int i = 0; i<quantity;i++){
            items[itemCount++] = product;
        }
        return true;
    }



    public int getItemCount() {
        return itemCount;
    }

    boolean isEmpty(){
        if (itemCount == 0)
            return true;
        return false;
    }

    double calculateSubtotal(){
        double total = 0;
        for (int i=0; i < itemCount; i++){
            total += items[i].getPrice();
        }
        return total;
    }

    void printCart(){
        if(isEmpty()){
            System.out.println("    (Empty)");
            return;
        }
        double sum = 0;
        for (int i=0; i < itemCount; i++){
            System.out.println(Integer.toString(i + 1) + items[i]);
            sum += items[i].getPrice();
        }
        System.out.println("----------------------------------");
        System.out.println(" Subtotal: " + sum + " SAR | Delivery: " + calculateDeliveryTotal() + " SAR");

    }

    public double calculateDeliveryTotal(){
        double sum = 0;
        for (int i=0; i < itemCount; i++){
            sum += items[i].calculateDeliveryFee();
        }
        return sum;
    }

    public int countOf(Product pro){
        if (pro == null)
            return 0;
        int count = 0;
        for (int i=0; i < itemCount; i++){
            if (items[i].equals(pro))
                count++;
        }
        return count;
    }

    public void removeProduct(Product pro){
        if (pro == null)
            return;
        boolean flag = false;
        for (int i=0; i < itemCount; i++){
            if (items[i].equals(pro))
                flag = true;
            if (flag && (i+1) != itemCount ){
                items[i] = items[i + 1];
            }
        }
        if (flag){
            items[itemCount-1] = null;
            itemCount--;
        }
    }


    public Product removeAt(int index) {
        if (index < 0 || index >= itemCount) {
            System.out.println("There is no item at position " + index + ".");
            return null;
        }

        Product removed = items[index];

        for (int i = index; i < itemCount-1; i++) {
            items[i] = items[i + 1];
        }

        items[itemCount-1] = null;
        itemCount--;

        System.out.println("Removed " + removed.getName() + ".");
        return removed;
    }







}
