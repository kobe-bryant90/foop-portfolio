public class enteroExtr{
    public static void main(String[] args){
        int seconds = 4000;
        double quiz1 = 85.0;
        double quiz2 = 90.0;
        double quiz3 = 78.0;
        
        int hours = seconds / 3600;
        int minutes = (seconds % 3600) / 60;
        int sec = seconds % 60;
        System.out.println("4000 seconds = " + hours + " hr " + minutes + " min " + sec + " sec");
        
        double avg = (quiz1 + quiz2 + quiz3)/3;
        System.out.println("Average of 85, 90, 78 = " + avg);
        
        System.out.println("Is " + seconds + " even? " + (seconds % 2 == 0));
    }
}
