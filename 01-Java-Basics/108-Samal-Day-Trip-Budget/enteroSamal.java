import java.util.Scanner;

public class enteroSamal{
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);
        
        String lead = input.nextLine();
        int grSize = input.nextInt();
        int travelTime = input.nextInt();
        double budget = input.nextDouble();
        
        double boatFare = (2*30.00f)*grSize;
        
        double entranceFee = 150.00f*grSize;
        
        final double cottage = 1500.00f;
        
        double total = (boatFare+entranceFee+cottage);
        double perPerson = total/grSize;
        
        String head1 = "Item";
        String head2 = "Amount (P)";
        String bf = "Boat Fare";
        String ef = "Entrance Fee";
        String c = "Cottage";
        String t = "Total";
        String perp = "Per Person";
        
        System.out.println("Day Trip to \"Island Garden City of Samal\"");
        System.out.printf("Leader: %s%n", lead);
        System.out.printf("Group Size: %d%n", grSize);
        System.out.printf("%-14s%12s%n", head1, head2);
        System.out.printf("%-14s%12.2f%n", bf, boatFare);
        System.out.printf("%-14s%12.2f%n", ef, entranceFee);
        System.out.printf("%-14s%12.2f%n", c, cottage);
        System.out.printf("%-14s%12.2f%n", t, total);
        System.out.printf("%-14s%12.2f%n", perp, perPerson);
        System.out.printf("Travel Time: %d hr %d min%n", travelTime/60, travelTime%60);
        System.out.printf("Within Budget: %b", perPerson <= budget);
    }
}