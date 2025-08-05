import java.util.Scanner;

public class SafeInput {

    public static String getNonEmptyString(Scanner sc, String prompt) {
        String input;
        do {
            System.out.print(prompt + ": ");
            input = sc.nextLine().trim();
        } while (input.isEmpty());
        return input;
    }

    public static int getRangedInt(Scanner sc, String prompt, int low, int high) {
        int value = 0;
        boolean valid = false;
        do {
            System.out.print(prompt + " [" + low + " - " + high + "]: ");
            if (sc.hasNextInt()) {
                value = sc.nextInt();
                sc.nextLine(); // consume newline
                if (value >= low && value <= high) {
                    valid = true;
                } else {
                    System.out.println("❌ Out of range.");
                }
            } else {
                System.out.println("❌ Invalid input.");
                sc.nextLine(); // consume bad input
            }
        } while (!valid);
        return value;
    }

    public static boolean getYNConfirm(Scanner sc, String prompt) {
        String input;
        do {
            System.out.print(prompt + " [Y/N]: ");
            input = sc.nextLine().trim().toUpperCase();
            if (input.equals("Y")) return true;
            if (input.equals("N")) return false;
            System.out.println("❌ Invalid response.");
        } while (true);
    }
}