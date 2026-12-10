public class Uniform extends CoopItem{
    private String size;
    
    public Uniform(){}
    
    public Uniform(String name, double price, String size){
        super(name, price);
        this.size = size;
    }
    
    public String setSize(String size){
        if (size.equals("S") || size.equals("M") || size.equals("L") || size.equals("XL")){
            this.size = size;
            return size;
        } else {
            System.out.printf("Invalid size: %s. Only S, M, L, or XL is allowed.%n", size);
            return this.size;
        }
    }
    
    public String getSize(){
        return size;
    }
    
    public String getName(){
        return super.getName();
    }
    
    public double getPrice(){
        return super.getPrice();
    }
    
    @Override
    public double setPrice(double price){
        super.setPrice(price);
        return price;
    }
    
    public void showInfo(){
        super.showInfo();
        System.out.println("Size: " +  size);
    }
}