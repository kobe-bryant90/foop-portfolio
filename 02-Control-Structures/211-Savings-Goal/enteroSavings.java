import java.util.Scanner;

public class enteroSavings{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        String item = input.nextLine();
        double price = input.nextDouble();
        double saved = input.nextDouble();
        double total = 0;
       
        int week = 1;
        while (total < price){
            total = (double) week*saved;
            week++;
            System.out.printf("Week %d: P%.2f%n", (week - 1), total);
        }
        
        System.out.println("Item: " + item);
        System.out.println("Weeks Needed: " + (week - 1));
        System.out.printf("Extra Money: P%.2f", (total - price));
    }
}