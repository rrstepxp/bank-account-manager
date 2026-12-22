// ConsoleInput.java
// Safe prompts: bad input re-asks the question instead of crashing the program.

import java.util.Scanner;

public class ConsoleInput {
    private final Scanner in;

    public ConsoleInput(Scanner in) {
        this.in = in;
    }

    // Returns null if input ends (Ctrl+D / end of file)
    public String readLine(String prompt) {
        System.out.print(prompt);
        if (!in.hasNextLine()) return null;
        return in.nextLine().trim();
    }

    // Keeps asking until it gets a whole number. Returns null if input ends.
    public Integer readInt(String prompt) {
        while (true) {
            String line = readLine(prompt);
            if (line == null) return null;
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    // Keeps asking until it gets a number. Accepts "1,250.50" and "$1250.50".
    public Double readDouble(String prompt) {
        while (true) {
            String line = readLine(prompt);
            if (line == null) return null;
            try {
                return Double.parseDouble(line.replace(",", "").replace("$", ""));
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number, like 1250.50.");
            }
        }
    }

    public boolean confirm(String prompt) {
        String line = readLine(prompt + " (y/n): ");
        return line != null && line.equalsIgnoreCase("y");
    }
}
