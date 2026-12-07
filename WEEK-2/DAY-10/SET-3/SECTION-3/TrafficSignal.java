import java.util.Scanner;

public class TrafficSignal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter traffic signal (RED/YELLOW/GREEN): ");
        String signal = sc.next().toUpperCase();

        switch (signal) {
            case "RED":
                System.out.println("STOP");
                break;

            case "YELLOW":
                System.out.println("WAIT");
                break;

            case "GREEN":
                System.out.println("GO");
                break;

            default:
                System.out.println("Invalid Signal");
        }
    }
}