import java.util.Scanner;

public class enteroShirt{
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);
        
        int shirtnumber = input.nextInt();
        input.nextLine();
        String name = input.nextLine();
        char size = input.next().charAt(0);
        double payment = input.nextDouble();
        
        final double price = 285.00f;
        
        double total = shirtnumber*price;
        double balance = total-payment;
        
        double result = 100*(payment/total);
        int percent = (int) result;
        
        boolean fullyPaid = payment >= total;
        
        System.out.printf("Buyer: %s%n", name);
        System.out.printf("Size: %c%n", size);
        System.out.printf("Shirts: %d%n", shirtnumber);
        System.out.printf("Packs of 5: %d%n", shirtnumber/5);
        System.out.printf("Loose Shirts: %d%n", shirtnumber%5);
        System.out.printf("Total Cost: P%.2f%n", total);
        System.out.printf("Amount Paid: P%.2f%n", payment);
        System.out.printf("Balance: P%.2f%n", balance);
        System.out.printf("Percent Paid: %d%%%n", percent);
        System.out.printf("Fully Paid: %b%n", fullyPaid);
    }
}