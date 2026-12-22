// BankFile.java
// All reading and writing of bank.dat lives here, so the three programs
// share one record layout instead of each repeating it.

import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

public class BankFile implements Closeable {
    // Bytes per record: int(4) + 8 chars * 2 bytes + double(8) = 28
    public static final int RECORD_SIZE = 4 + (2 * BankAccount.NAME_LEN) + 8;
    public static final int SLOTS = 10000;          // slots 0..9999
    public static final String DEFAULT_FILE = "bank.dat";

    private final RandomAccessFile raf;

    private BankFile(RandomAccessFile raf) {
        this.raf = raf;
    }

    // Open for reading only. Fails with a clear message if the file isn't there.
    public static BankFile openForReading(String path) throws IOException {
        File f = new File(path);
        if (!f.exists()) {
            throw new IOException(path + " not found. Run CreateBankFile first.");
        }
        BankFile bf = new BankFile(new RandomAccessFile(f, "r"));
        bf.checkSize();
        return bf;
    }

    // Open for writing. Creates and formats the file only if it doesn't exist yet,
    // so running CreateBankFile again never wipes saved accounts.
    public static BankFile openForWriting(String path) throws IOException {
        File f = new File(path);
        boolean isNew = !f.exists() || f.length() == 0;
        BankFile bf = new BankFile(new RandomAccessFile(f, "rw"));
        if (isNew) {
            bf.formatBlank();
        } else {
            bf.checkSize();
        }
        return bf;
    }

    // Write 10,000 blank records
    private void formatBlank() throws IOException {
        BankAccount blank = BankAccount.blank();
        for (int i = 0; i < SLOTS; i++) {
            write(i, blank);
        }
    }

    // Guard against a corrupted or wrong file
    private void checkSize() throws IOException {
        long expected = (long) SLOTS * RECORD_SIZE;
        if (raf.length() != expected) {
            throw new IOException("bank file is " + raf.length()
                    + " bytes, expected " + expected + ". It may be corrupted.");
        }
    }

    public BankAccount read(int slot) throws IOException {
        raf.seek((long) slot * RECORD_SIZE);
        int acct = raf.readInt();
        StringBuilder name = new StringBuilder(BankAccount.NAME_LEN);
        for (int i = 0; i < BankAccount.NAME_LEN; i++) {
            name.append(raf.readChar());
        }
        double bal = raf.readDouble();
        return new BankAccount(acct, name.toString(), bal);
    }

    public void write(int slot, BankAccount a) throws IOException {
        raf.seek((long) slot * RECORD_SIZE);
        raf.writeInt(a.getAccountNumber());
        String name = a.getLastName();
        for (int i = 0; i < BankAccount.NAME_LEN; i++) {
            raf.writeChar(name.charAt(i));
        }
        raf.writeDouble(a.getBalance());
    }

    // Save an account in the slot that matches its account number
    public void save(BankAccount a) throws IOException {
        write(a.getAccountNumber(), a);
    }

    public void delete(int acct) throws IOException {
        write(acct, BankAccount.blank());
    }

    @Override
    public void close() throws IOException {
        raf.close();
    }
}
