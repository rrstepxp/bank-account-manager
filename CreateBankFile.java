// CreateBankFile.java
// Creates bank.dat (10,000 fixed-size slots) the first time it runs,
// then lets the user add, update, or delete accounts.
// Running it again keeps existing accounts instead of wiping the file.

import java.io.File;
import java.io.IOException;
import java.util.Scanner;

public class CreateBankFile {

    public static void main(String[] args) {
        String path = args.length > 0 ? args[0] : BankFile.DEFAULT_FILE;
        boolean existed = new File(path).exists();

        try (BankFile bank = BankFile.openForWriting(path);
             Scanner scanner = new Scanner(System.in)) {

            ConsoleInput input = new ConsoleInput(scanner);
            System.out.println(existed
                    ? "Opened existing file: " + path
                    : "Created new file with 10,000 blank records: " + path);

            int saved = 0;
            while (true) {
                Integer acct = input.readInt("\nAccount number (0-9998, 9999 to stop): ");
                if (acct == null || acct == 9999) break;
                if (!BankAccount.isValidAccountNumber(acct)) {
                    System.out.println("Out of range. Use 0 to 9998.");
                    continue;
                }

                // Don't silently overwrite an existing account
                BankAccount current = bank.read(acct);
                if (!current.isBlank()) {
                    System.out.println("Account already exists: " + current);
                    String choice = input.readLine("Update (u), delete (d), or skip (s)? ");
                    // Re-ask until the answer is one of the three choices
                    while (choice != null && !choice.equalsIgnoreCase("u")
                            && !choice.equalsIgnoreCase("d") && !choice.equalsIgnoreCase("s")) {
                        System.out.println("Please type u, d, or s.");
                        choice = input.readLine("Update (u), delete (d), or skip (s)? ");
                    }
                    if (choice == null) break;
                    if (choice.equalsIgnoreCase("d")) {
                        if (input.confirm("Delete account " + String.format("%04d", acct) + "?")) {
                            bank.delete(acct);
                            System.out.println("Deleted.");
                        }
                        continue;
                    }
                    if (!choice.equalsIgnoreCase("u")) continue;
                }

                String name = input.readLine("Last name (stored as 8 characters): ");
                if (name == null) break;
                if (name.isEmpty()) {
                    System.out.println("Name can't be blank.");
                    continue;
                }
                if (name.length() > BankAccount.NAME_LEN) {
                    System.out.println("Note: name will be shortened to \""
                            + BankAccount.pad(name).trim() + "\".");
                }

                // Re-ask just the balance if it's out of range
                Double bal = input.readDouble("Balance (0.00 to 99,000.00): ");
                while (bal != null && !BankAccount.isValidBalance(bal)) {
                    System.out.println("Balance must be between 0 and 99,000.00.");
                    bal = input.readDouble("Balance (0.00 to 99,000.00): ");
                }
                if (bal == null) break;

                BankAccount account = new BankAccount(acct, name, bal);
                bank.save(account);
                saved++;
                System.out.println("Saved: " + account);
            }

            System.out.println("\nDone. " + saved + " record(s) saved to " + path);
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}
