package Switch_and_Nested;
import java.util.Scanner;
public class NestedSwitch_3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int empID = sc.nextInt();
        String department = sc.next();

        // Nested switch is simply a switch statement under a switch statement (like if under an if condition).
        // it means you can add multiple switch cases in a condition.

        switch (empID){
            case 1:
                System.out.println("Jayendra kasera");
                break;
            case 2:
                System.out.println("vijendra kasera");
                break;
            case 3:
                System.out.println("shubham");
                break;
            case 4:
                System.out.println("siddharth");
                switch (department){
                    case "IT" :
                        System.out.println("IT department");
                        break;
                    case "accounts":
                        System.out.println("accounts department");
                        break;
                    case "mngmnt" :
                        System.out.println("management department");
                        break;
                    case "HO":
                        System.out.println("HO department");
                        break;
                    default:
                        System.out.println("no dept");
                }
                break;
            default:
                System.out.println("Not an valid employee ID");
        }



    }
}
