// BankAccount.java
// One bank account record: account number, last name, and balance.

public class BankAccount {
    public static final int NAME_LEN = 8;          // names are stored as exactly 8 chars
    public static final int MIN_ACCT = 0;
    public static final int MAX_ACCT = 9998;       // valid accounts 0..9998 (9999 = quit)
    public static final double MAX_BALANCE = 99000.00;
    public static final int BLANK = -1;            // account number for an empty slot

    private final int accountNumber;
    private final String lastName;                 // always padded/truncated to 8 chars
    private final double balance;

    public BankAccount(int accountNumber, String lastName, double balance) {
        this.accountNumber = accountNumber;
        this.lastName = pad(lastName);
        this.balance = balance;
    }

    // An empty slot in the file
    public static BankAccount blank() {
        return new BankAccount(BLANK, "", 0.0);
    }

    public int getAccountNumber() { return accountNumber; }
    public String getLastName()   { return lastName; }
    public double getBalance()    { return balance; }
    public boolean isBlank()      { return accountNumber == BLANK; }

    public static boolean isValidAccountNumber(int acct) {
        return acct >= MIN_ACCT && acct <= MAX_ACCT;
    }

    public static boolean isValidBalance(double bal) {
        return bal >= 0 && bal <= MAX_BALANCE;
    }

    // Pad or truncate a name to exactly 8 characters
    public static String pad(String s) {
        String t = (s == null ? "" : s.trim());
        if (t.length() > NAME_LEN) return t.substring(0, NAME_LEN);
        StringBuilder b = new StringBuilder(t);
        while (b.length() < NAME_LEN) b.append(' ');
        return b.toString();
    }

    @Override
    public String toString() {
        return String.format("%04d  %-8s  $%,10.2f", accountNumber, lastName.trim(), balance);
    }
}
