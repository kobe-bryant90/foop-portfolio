import java.util.Scanner;

public class enteroGradeCalculator{
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);
        
        String name = input.nextLine();
        double wriwor = input.nextDouble();
        double perta = input.nextDouble();
        final double passrate = 75.00f;
        
        double gbe = (wriwor*0.2)+(perta*0.5);
        double scoreneeded = (passrate-gbe)/0.3;
        
        System.out.printf("Name: %s%n", name);
        System.out.printf("Written Work: %.2f%n", wriwor);
        System.out.printf("Performance Task: %.2f%n", perta);
        System.out.printf("Grade Before Exam: %.2f%n", gbe);
        System.out.printf("Exam Score Needed: %.2f%n", scoreneeded);
        System.out.printf("Highest Possible Grade: %.2f%n", (100*0.3)+gbe);
    
    }
}