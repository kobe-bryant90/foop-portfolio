import java.util.Scanner;

public class enteroFareTwo{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        char passengerType = input.next().charAt(0);
        
        final double minFare = 13.00;
        final double discount = 0.80;
        
        double fare;
        if (passengerType == 'S'){
            System.out.println("Passenger: Student");
            fare = minFare*discount;
        } else if (passengerType == 'C'){
            System.out.println("Passenger: Senior Citizen");
            fare = minFare*discount;
        } else if (passengerType == 'P'){
            System.out.println("Passenger: PWD");
            fare = minFare*discount;
        } else {
            System.out.println("Passenger: Regular");
            fare = minFare;
        }
        
        System.out.printf("Fare: P%.2f%n", fare);
        input.close();
        }
    }