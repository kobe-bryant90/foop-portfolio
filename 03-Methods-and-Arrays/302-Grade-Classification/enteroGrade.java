import java.util.Scanner;

public class enteroGrade{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        System.out.print("How many grades will you input?: ");
        int scoreCount = input.nextInt();
        int[] grade = new int[scoreCount];
        
        int pass = 0;
        int fail = 0;
        
        for (int i = 0; i < scoreCount; i++){
            System.out.printf("Enter grade %d: ", (i+1));
            grade[i] = input.nextInt();
            
            if (grade[i] >= 75){
                pass++;
            } else {
                fail++;
            }
        }
        System.out.println("Results:");
        System.out.printf("Pass: %d%n", pass);
        System.out.printf("Fail: %d", fail);
    }
}