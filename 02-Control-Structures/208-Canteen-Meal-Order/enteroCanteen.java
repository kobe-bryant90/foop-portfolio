import java.util.Scanner;

public class enteroCanteen{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        int mealNumber = input.nextInt();
        int quantity = input.nextInt();
        
        String meal = "Invalid meal number.";
        double price;
        switch (mealNumber){
            case 1:
                meal = "Chicken Adobo with Rice";
                price = 65.00;
                
                System.out.printf("Meal: %s%n", meal);
                System.out.printf("Price: P%.2f%n", price);
                System.out.printf("Quantity: %d%n", quantity);
                System.out.printf("Total: P%.2f", ((double) quantity*price));
                break;
            case 2:
                meal = "Pork Sinigang with Rice";
                price = 75.00;
                
                System.out.printf("Meal: %s%n", meal);
                System.out.printf("Price: P%.2f%n", price);
                System.out.printf("Quantity: %d%n", quantity);
                System.out.printf("Total: P%.2f", ((double) quantity*price));
                break;
            case 3:
                meal = "Pancit Canton";
                price = 45.00;
                
                System.out.printf("Meal: %s%n", meal);
                System.out.printf("Price: P%.2f%n", price);
                System.out.printf("Quantity: %d%n", quantity);
                System.out.printf("Total: P%.2f", ((double) quantity*price));
                break;
            case 4:
                meal = "Tortang Talong with Rice";
                price = 55.00;
                
                System.out.printf("Meal: %s%n", meal);
                System.out.printf("Price: P%.2f%n", price);
                System.out.printf("Quantity: %d%n", quantity);
                System.out.printf("Total: P%.2f", ((double) quantity*price));
                break;
            default:
                System.out.println("Invalid meal number.");
        }
        
        }
    }
