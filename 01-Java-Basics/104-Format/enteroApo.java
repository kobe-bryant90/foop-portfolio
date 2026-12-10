public class enteroApo{
    public static void main (String[] args){
        String mountainName = "Mount Apo";
        int height = 2954;
        float heightFt = (height*3.28084f);
        
        System.out.printf("Mountain: %s%n", mountainName);
        System.out.printf("Height: %d meters%n", height);
        System.out.printf("Height in feet: %.2f", heightFt);
    }
}