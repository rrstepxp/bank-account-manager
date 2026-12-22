// ReadBankAccountsRandomly.java
// Looks up one account at a time by jumping straight to its slot
// (account number * record size) instead of reading the whole file.

import java.io.IOException;
import java.util.Scanner;

public class ReadBankAccountsRandomly {

    public static void main(String[] args) {
        String path = args.length > 0 ? args[0] : BankFile.DEFAULT_FILE;

        try (BankFile bank = BankFile.openForReading(path);
             Scanner scanner = new Scanner(System.in)) {

            ConsoleInput input = new ConsoleInput(scanner);
            while (true) {
                Integer acct = input.readInt("Account number to view (0-9998, 9999 to quit): ");
                if (acct == null || acct == 9999) break;
                if (!BankAccount.isValidAccountNumber(acct)) {
                    System.out.println("Out of range. Use 0 to 9998.");
                    continue;
                }

                BankAccount a = bank.read(acct);
                if (a.isBlank()) {
                    System.out.printf("No account %04d on file.%n", acct);
                } else {
                    System.out.println(a);
                }
            }
            System.out.println("Goodbye.");
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}
