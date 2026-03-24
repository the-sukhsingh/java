
public class Conditional {

    public static void main(String[] args) {
        int x, y;
        x = 10;
        y = 20;
        if (x < y) {
            System.out.println("x is less than y");
        }
        x = x * 2;
        if (x == y) {
            System.out.println("x now equal to y");
        }
        x = x * 2;
        if (x > y) {
            System.out.println("x now greater than y");
        }
        // this won't display anything
        if (x == y) {
            System.out.println("you won't see this");
        } else if (x >= y) {
            System.out.println("It is in else if...");
        }

        int b = 45;
        switch (b) {
            case 12 ->
                System.out.println("Value of b is 12");
            case 45 ->
                System.out.println("Value of b is 45");
            default ->
                System.out.println("No case matched");
        }


        // Old 
        int choice = 2;
        switch (choice) {
            case 1:
                printMessage("Option 1 selected");
                break;
            case 2:
                printMessage("Option 2 selected");
                break;
            case 3:
                printMessage("Option 3 selected");
                break;
            default:
                printMessage("Invalid option");
                break;
        }
    }

    public static void printMessage(String message) {
        System.out.println(message);
    }
}


/*
x is less than y
x now equal to y
x now greater than y
It is in else if...
Value of b is 45
Option 2 selected
 */
