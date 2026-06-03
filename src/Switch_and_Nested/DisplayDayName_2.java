package Switch_and_Nested;
import java.util.Scanner;
public class DisplayDayName_2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number b/w 1 to 7 to know the day : ");
        int day = sc.nextInt();

        switch (day){
            case 1 -> System.out.println("Monday");
            case 2 -> System.out.println("Tuesday");
            case 3 -> System.out.println("Wednesday");
            case 4 -> System.out.println("Thursday");
            case 5 -> System.out.println("Friday");
            case 6 -> System.out.println("Saturday");
            case 7 -> System.out.println("Sunday");
            default -> System.out.println("Enter a valid input between 1 to 7 only.");
        }

        // check that the day is weekday or weekend
        System.out.println("check that the day is weekday or weekend");
        System.out.println("Enter a number b/w 1 to 7 to check the day : ");
        int dayChk = sc.nextInt();
        switch (dayChk){
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
                System.out.println("Weekday");
            case 6:
            case 7:
                System.out.println("Weekend");
            default:
                System.out.println("Give input between 1 and 7 only.");
        }
    }
}
