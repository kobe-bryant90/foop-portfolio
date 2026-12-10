import java.util.Scanner;

public class enteroPE{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        String exercise = input.nextLine();
        int sets = input.nextInt();
        int reps = input.nextInt();
        
        int totalReps = (sets*reps);
        
        System.out.println("Exercise: " + exercise);
        for (int set = 1; set <= sets; set++){
            System.out.print("Set " + set + ": ");
            for (int rep = 1; rep <= reps; rep++){
                System.out.printf("%d ", rep);
            }
            System.out.println();
        }
        System.out.println("Total Reps: " + totalReps);
    }
}
