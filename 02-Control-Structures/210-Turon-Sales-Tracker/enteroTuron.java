import java.util.Scanner;

public class enteroTuron{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        int pieces;
        int days = input.nextInt();
        int total = 0;
        int sod = 0;
        
        double price = 15.00;
        
        for (int i = 1; i <= days; i++){
            pieces = input.nextInt();
            total += pieces;
                
            System.out.println("Day " + i + ": " + pieces + " pieces");
            
            if (pieces >= 120){
                sod++;
            }
        }
        
        double sales = (double) total*price;
        double average = (double) total/days;
        
        System.out.println("Total Pieces: " + total);
        System.out.printf("Total Sales: P%.2f%n", sales);
        System.out.printf("Average per Day: %.2f%n", average);
        System.out.println("Sold-Out Days: " + sod);
    }
}