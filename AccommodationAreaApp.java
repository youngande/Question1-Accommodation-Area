import java.util.Scanner;

class Area {
    protected String name;
    protected int occupants;
    protected boolean[] lights = new boolean[3];

    public Area(String name) {
        this.name = name;
        this.occupants = 0;
    }

    public void addOccupants(int n) {
        occupants += n;
    }

    public void removeOccupants(int n) {
        if (n > occupants) occupants = 0;
        else occupants -= n;
    }

    public void switchLightOn(int num) {
        if (num >= 1 && num <= 3) lights[num - 1] = true;
    }

    public void switchLightOff(int num) {
        if (num >= 1 && num <= 3) lights[num - 1] = false;
    }

    public void reportStatus() {
        System.out.println("Area: " + name);
        System.out.println("Occupants: " + occupants);
        for (int i = 0; i < 3; i++) {
            System.out.println("Light " + (i + 1) + ": " + (lights[i] ? "ON" : "OFF"));
        }
    }
}

class GymArea extends Area {
    public GymArea() {
        super("Gym Area");
    }
}

class SwimmingArea extends Area {
    public SwimmingArea() {
        super("Swimming Area");
    }
}

public class AccommodationAreaApp {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        GymArea gym = new GymArea();
        SwimmingArea pool = new SwimmingArea();
        Area activeArea = gym;
        char choice;

        System.out.println("=== Speke Apartments Accommodation Control ===");

        do {
            System.out.println("\nMain Menu:");
            System.out.println("S – Select active area (G = Gym, P = Swimming)");
            System.out.println("W – Add occupants");
            System.out.println("X – Remove occupants");
            System.out.println("Y – Switch ON a light (1–3)");
            System.out.println("Z – Switch OFF a light (1–3)");
            System.out.println("R – Report status");
            System.out.println("Q – Quit");
            System.out.print("Enter choice: ");
            choice = input.next().toUpperCase().charAt(0);

            switch (choice) {
                case 'S':
                    System.out.print("Select Area (G = Gym, P = Swimming): ");
                    char areaChoice = input.next().toUpperCase().charAt(0);
                    if (areaChoice == 'G') activeArea = gym;
                    else if (areaChoice == 'P') activeArea = pool;
                    else System.out.println("Invalid area selected!");
                    break;

                case 'W':
                    System.out.print("Enter number of occupants to add: ");
                    if (input.hasNextInt()) {
                        int n = input.nextInt();
                        if (n > 0) activeArea.addOccupants(n);
                        else System.out.println("Enter a positive number.");
                    } else {
                        System.out.println("Invalid input! Must be an integer.");
                        input.next();
                    }
                    break;

                case 'X':
                    System.out.print("Enter number of occupants to remove: ");
                    if (input.hasNextInt()) {
                        int n = input.nextInt();
                        if (n > 0) activeArea.removeOccupants(n);
                        else System.out.println("Enter a positive number.");
                    } else {
                        System.out.println("Invalid input! Must be an integer.");
                        input.next();
                    }
                    break;

                case 'Y':
                    System.out.print("Enter light number to switch ON (1–3): ");
                    if (input.hasNextInt()) {
                        int num = input.nextInt();
                        if (num >= 1 && num <= 3) activeArea.switchLightOn(num);
                        else System.out.println("Light number must be 1, 2, or 3.");
                    } else {
                        System.out.println("Invalid input! Must be an integer.");
                        input.next();
                    }
                    break;

                case 'Z':
                    System.out.print("Enter light number to switch OFF (1–3): ");
                    if (input.hasNextInt()) {
                        int num = input.nextInt();
                        if (num >= 1 && num <= 3) activeArea.switchLightOff(num);
                        else System.out.println("Light number must be 1, 2, or 3.");
                    } else {
                        System.out.println("Invalid input! Must be an integer.");
                        input.next();
                    }
                    break;

                case 'R':
                    activeArea.reportStatus();
                    break;

                case 'Q':
                    System.out.println("Exiting program... Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 'Q');

        input.close();
    }
}
