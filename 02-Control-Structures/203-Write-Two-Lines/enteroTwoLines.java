import java.util.Scanner;

public class enteroTwoLines{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        double price = input.nextDouble();
        int quantity = input.nextInt();
        double payment = input.nextDouble();
        
        double total = (double) price*quantity;
        
        System.out.printf("Total: P%.2f%n", total);
        System.out.printf("Cash: P%.2f%n", payment);
        System.out.printf("Change: P%.2f%n", payment-total);
        
    }
}