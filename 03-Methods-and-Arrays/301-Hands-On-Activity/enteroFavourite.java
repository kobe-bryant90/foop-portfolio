import java.util.Scanner;

public class enteroFavourite{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        int[] favouriteNumbers = new int[5];
        
        for (int i = 0; i < 5; i++){
            favouriteNumbers[i] = input.nextInt();
        }
        System.out.println("Your favorite numbers are:");
        for (int i = 0; i < 5; i++){
            System.out.printf("Number %d: %d%n", (i+1), favouriteNumbers[i]);
        }
    }
}