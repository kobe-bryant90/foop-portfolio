import java.util.Scanner;

public class enteroRCC{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        String name = input.nextLine();
        double gradeOne = input.nextDouble();
        double gradeTwo = input.nextDouble();
        double gradeThree = input.nextDouble();
        double gradeFour = input.nextDouble();
        
        double average = (gradeOne+gradeTwo+gradeThree+gradeFour)/4;
        
        String descriptor;
        String remarks;
        if (average >= 90){
            descriptor = "Outstanding";
            remarks = "Passed";
        } else if (average >= 85){
            descriptor = "Very Satisfactory";
            remarks = "Passed";
        } else if (average >= 80){
            descriptor = "Satisfactory";
            remarks = "Passed";
        } else if (average >= 75){
            descriptor = "Fairly Satisfactory";
            remarks = "Passed";
        } else {
            descriptor = "Did Not Meet Expectations";
            remarks = "Failed";
        }
        
        String honors;
        if (average >= 98){
            honors = "With Highest Honors";
        } else if (average >= 95){
            honors = "With High Honors";
        } else if (average >= 90){
            honors = "With Honors";
        } else {
            honors = "None";
        }
        
        System.out.println("Name: " + name);
        System.out.printf("Average: %.2f%n", average);
        System.out.printf("Descriptor: %s%n", descriptor);
        System.out.printf("Remarks: %s%n", remarks);
        System.out.printf("Honor: %s%n", honors);
    }
}