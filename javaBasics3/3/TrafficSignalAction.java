import java.util.Scanner;

class TrafficSignalAction {
    public static void main(String[] args) {
        Scanner sa = new Scanner(System.in);
        System.out.println("Enter traffic signal color (RED, YELLOW, GREEN):");
        String signal = sa.next().toUpperCase();

        switch (signal) {
            case "RED":
                System.out.println("STOP");
                break;
            case "YELLOW":
                System.out.println("READY / SLOW DOWN");
                break;
            case "GREEN":
                System.out.println("GO");
                break;
            default:
                System.out.println("Invalid traffic signal");
        }
        sa.close();
    }
}