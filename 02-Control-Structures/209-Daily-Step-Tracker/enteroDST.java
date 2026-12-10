import java.util.Scanner;

public class enteroDST{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        int steps;
        int total = 0;
        int goalDays = 0;
        
        int day = input.nextInt();
        
        for (int i = 1; i <= day; i++){
            steps = input.nextInt();
            total += steps;
            
            System.out.println("Day " + i + ": " + steps + " steps");
            
            if (steps >= 10000){
                goalDays = goalDays + 1;
            }
        }
        
        double average = (double) total/day;
        System.out.println("Total Steps: " + total);
        System.out.printf("Average Steps: %.2f%n", average);
        System.out.printf("Days Goal Reached: %d", goalDays);
    }
}