import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean[] seats = new boolean[10];
        boolean isFlightFull = false;
        int choice = 0;
        char secondChoice = 0;
        while (!isFlightFull) {
            System.out.print("Enter 1 for FC, 2 for Econ: ");
            choice = scanner.nextInt();
            if (choice == 1) {
                if (isFCFull(seats)) {
                    System.out.print("FC is full, would you like Econ (1 for Y, 2 for N): ");
                    choice = scanner.nextInt();
                    if (choice == 1) {
                        assignEcon(seats);
                    } else {
                        break;
                    }
                } else {
                    assignFC(seats);
                }
            } else if (choice == 2) {
                if (isEconFull(seats)) {
                    System.out.print("Econ is full, would you like FC (1 for Y, 2 for N): ");
                    choice = scanner.nextInt();
                    if (choice == 1) {
                        assignFC(seats);
                    } else {
                        break;
                    }
                } else {
                    assignEcon(seats);
                }
            }
            if ((isFCFull(seats)) && (isEconFull(seats))) {
                System.out.println("Next flight leaves in 3 hours!!!");
                isFlightFull = true;
            }
        }
    }

    private static boolean isFCFull(boolean[] argSeats) {
        if (argSeats[4]) {
            return true;
        } else {
            return false;
        }
    }

    private static boolean isEconFull(boolean[] argSeats) {
        if (argSeats[9]) {
            return true;
        } else {
            return false;
        }
    }

    private static void assignFC(boolean[] argSeats) {
        for (int i = 0; i < 5; i++) {
            if (!argSeats[i]) {
                argSeats[i] = true;
                System.out.println("Boarding Pass");
                System.out.println("Assigned Seat " + (i + 1));
                break;
            }
        }
    }

    private static void assignEcon(boolean[] argSeats) {
        for (int i = 5; i < argSeats.length; i++) {
            if (!argSeats[i]) {
                argSeats[i] = true;
                System.out.println("Boarding Pass");
                System.out.println("Assigned Seat " + (i + 1));
                break;
            }
        }
    }
}
