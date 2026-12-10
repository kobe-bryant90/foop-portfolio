public class CoopItem{
    private String name;
    private double price;
    
    public CoopItem(){}
    
    public CoopItem(String name, double price){
        this.name = name;
        this.price = price;
    }
    
    public double setPrice(double price){
        if (price > 0){
            this.price = price;
            return price;
        } else {
            return price;
        }
    }
    
    public String getName(){
        return name;
    }
    
    public double getPrice(){
        return price;
    }
    
    public void showInfo(){
        System.out.println("Item: " + name);
        System.out.printf("Price: P%.2f%n", price);
    }
}