public class Book extends CoopItem{
    private String author;
    
    public Book(){}
    
    public Book(String name, double price, String author){
        super(name, price);
        this.author = author;
    }
    
    public String getAuthor(){
        return author;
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
        System.out.println("Author: " +  author);
    }
}