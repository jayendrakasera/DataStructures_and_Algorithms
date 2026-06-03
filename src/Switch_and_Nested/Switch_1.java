package Switch_and_Nested;
import java.util.Scanner;
public class Switch_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter name of a fruit : ");
        String fruit = sc.next();

        switch (fruit){  // take cursor on switch press alt+enter and tap on replace with enhanced switch statements, it will add more clarity to code.
            case "Mango":
                System.out.println("King of fruits.");
            break;
            case "Apple":
                System.out.println("A sweet red fruit.");
                break;
            case "orange":
                System.out.println("round fruit tastes bitter");
                break;
            case "Grapes":
                System.out.println("Small fruit");
                break;
            default:
                System.out.println("invalid input!!");
        }
    }
}
