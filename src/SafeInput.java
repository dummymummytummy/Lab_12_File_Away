import java.util.Scanner;

public class SafeInput {
    private static final Scanner scanner = new Scanner(System.in);

    public static String getNonZeroLenString(String prompt) {
        String input;
        do {
            System.out.print(prompt + ": ");
            input = scanner.nextLine().trim();
        } while (input.length() == 0);
        return input;
    }

    public static String getRegExString(String prompt, String regex, String errorMsg) {
        String input;
        do {
            System.out.print(prompt + ": ");
            input = scanner.nextLine().trim();
            if (!input.matches(regex)) {
                System.out.println(errorMsg);
            } else {
                break;
            }
        } while (true);
        return input;
    }

    public static int getInt(String prompt, int min, int max) {
        int val;
        while (true) {
            System.out.print(prompt + " (" + min + "-" + max + "): ");
            String s = scanner.nextLine().trim();
            try {
                val = Integer.parseInt(s);
                if (val < min || val > max) {
                    System.out.println("Value out of range.");
                } else return val;
            } catch (NumberFormatException ex) {
                System.out.println("Please enter a valid integer.");
            }
        }
    }

    public static boolean getYNConfirm(String prompt) {
        while (true) {
            System.out.print(prompt + " (y/n): ");
            String s = scanner.nextLine().trim().toLowerCase();
            if (s.equals("y") || s.equals("yes")) return true;
            if (s.equals("n") || s.equals("no")) return false;
            System.out.println("Please type 'y' or 'n'.");
        }
    }
}
