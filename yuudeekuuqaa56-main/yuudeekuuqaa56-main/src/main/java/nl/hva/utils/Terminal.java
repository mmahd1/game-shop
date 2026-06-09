package nl.hva.utils;

import java.util.Scanner;

public class Terminal {

    private static final Scanner scanner = new Scanner(System.in);

    /**
     * Reads a line of text from the user.
     */
    public static String getString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    /**
     * Asks the user for an integer (with validation)
     */
    public static int getInt(String prompt) {
        while (true) {
            System.out.print(TextColor.YELLOW.getCode() + prompt + TextColor.RESET.getCode());
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                println("Please enter a valid number", TextColor.RED);
            }
        }
    }

    public static void println(String message) {
        System.out.println(message);
    }

    public static void println(String message, TextColor color) {
        println(color.getCode() + message + TextColor.RESET.getCode());
    }
}
