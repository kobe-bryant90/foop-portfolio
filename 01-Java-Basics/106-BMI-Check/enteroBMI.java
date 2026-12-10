import java.util.Scanner;

public class enteroBMI{
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);
        
        String name = input.nextLine();
        double weight = input.nextDouble();
        double height = (input.nextDouble())/100;
        double bmi = weight/(height*height);
        
        final double bmiLow = 18.5f;
        final double bmiHigh = 25.0f;
        
        boolean normal = bmi >= bmiLow && bmi < bmiHigh;
        
        System.out.printf("Name: %s%n", name);
        System.out.printf("Weight: %.2f kg%n", weight);
        System.out.printf("Height: %.2f m%n", height);
        System.out.printf("BMI: %.2f%n", bmi);
        System.out.printf("Normal BMI: %b", normal);
    }
}