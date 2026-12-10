import java.util.Scanner;

public class enteroCondominium{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        
        int startFloor = input.nextInt();
        int endFloor = input.nextInt();
        int unit = input.nextInt();
        
        int totalUnits = 0;
        
        for (int floor = startFloor; floor <= endFloor; floor++){
            if (floor == 13){
                continue;
            }
            System.out.printf("Floor %d: ", floor);
            for (int i = 1; i <= unit; i++){
                System.out.printf("%d ", (floor*100)+i);
                totalUnits++;
            }
            System.out.println();
        }
        System.out.printf("Total Units: %d", totalUnits);
    }
}