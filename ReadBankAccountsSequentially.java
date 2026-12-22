// ReadBankAccountsSequentially.java
// Walks all 10,000 slots in order and prints every real account,
// followed by a count and total balance.

import java.io.IOException;

public class ReadBankAccountsSequentially {

    public static void main(String[] args) {
        String path = args.length > 0 ? args[0] : BankFile.DEFAULT_FILE;

        try (BankFile bank = BankFile.openForReading(path)) {
            System.out.println("Acct  Name        Balance");
            System.out.println("----  --------  -----------");

            int count = 0;
            double total = 0.0;
            for (int i = 0; i < BankFile.SLOTS; i++) {
                BankAccount a = bank.read(i);
                if (!a.isBlank()) {          // skip empty slots
                    System.out.println(a);
                    count++;
                    total += a.getBalance();
                }
            }

            System.out.println("----  --------  -----------");
            if (count == 0) {
                System.out.println("No accounts on file yet.");
            } else {
                System.out.printf("%d account(s), total balance $%,.2f%n", count, total);
            }
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
}
