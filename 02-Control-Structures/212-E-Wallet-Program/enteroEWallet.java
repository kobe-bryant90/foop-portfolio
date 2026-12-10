import java.util.Scanner;

public class enteroEWallet{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        double balance = input.nextDouble();
        
        double cashIn;
        double payment;
        int choice;
    
        do {
            choice = input.nextInt();
            switch (choice){
                case 1:
                    cashIn = input.nextDouble();
                    balance += cashIn;
                    System.out.printf("Cash In: P%.2f | Balance: P%.2f%n", cashIn, balance);
                    break;
                case 2:
                    payment = input.nextDouble();
                    if (balance >= payment){
                        balance -= payment;
                        System.out.printf("Payment: P%.2f | Balance: P%.2f%n", payment, balance);
                    } else {
                        System.out.println("Payment Declined. Not enough balance.");
                    }
                    break;
                case 3:
                    System.out.printf("Balance: P%.2f%n", balance);
                    break;
                case 4:
                    System.out.println("Thank you!");
                    System.out.printf("Final Balance: P%.2f", balance);
                    break;
                default:
                    System.out.println("Invalid Choice.");
            }
        } while (choice != 4);
    }
}
