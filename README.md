# Bank Account Manager (Java, Random-Access Files)

A command-line Java program that stores bank accounts in a fixed-size binary file and looks them up two ways: by reading every record in order, or by jumping straight to one record using its account number.

I first built this for ITC 2100 at Northeastern University. I rebuilt it to fix the gaps from the original: shared code, input validation, safer file handling, and update/delete support.

## How it works

`bank.dat` holds 10,000 fixed-size slots, one per possible account number (0 to 9998, with 9999 used as the quit code). Each record is exactly 28 bytes:

| Field | Type | Size |
|---|---|---|
| Account number | `int` (-1 = empty slot) | 4 bytes |
| Last name | 8 `char`s | 16 bytes |
| Balance | `double` | 8 bytes |

Because every record is the same size, account *n* always starts at byte `n × 28`. That makes a lookup a single `seek()` instead of a scan through the whole file.

## Programs

| Program | What it does |
|---|---|
| `CreateBankFile` | Creates `bank.dat` the first time, then adds, updates, or deletes accounts |
| `ReadBankAccountsSequentially` | Prints every account in order, with a count and total balance |
| `ReadBankAccountsRandomly` | Looks up any account by number |

## Design

- **`BankAccount`** holds one record and its validation rules (account range, balance range, 8-character names).
- **`BankFile`** is the only class that reads or writes `bank.dat`, so the record layout is defined in one place.
- **`ConsoleInput`** handles prompts. Bad input re-asks the question instead of crashing.

## What changed from the original

- The record layout and read/write code had been copied into all three programs. Now they share `BankAccount` and `BankFile`.
- Running `CreateBankFile` again used to wipe every saved account. Now it only formats the file when it doesn't exist yet.
- One typo, like letters where a number belongs, used to end the whole program. Now it just re-prompts.
- Negative balances are rejected.
- Entering an existing account number used to overwrite it silently. Now you choose to update, delete, or skip.
- The readers check that the file exists and is the right size before reading it.
- The sequential report now ends with an account count and total balance.

## Run it

Requires Java 8 or newer.

### Step 1: Download this project

Click the green **Code** button on this page, then **Download ZIP**, and unzip it. You'll get a folder called `bank-account-manager-main`.

### Step 2: Start it

**Mac (Terminal):**
1. Open Terminal.
2. Type `sh` followed by a space. Don't press Enter yet.
3. Drag the **`run.sh`** file from the unzipped folder into the Terminal window.
4. Press Enter.

Dragging the file fills in the right path, so it works no matter where the folder is or what it's named.

**Windows (Command Prompt):**
- Double-click **`run.bat`** in the unzipped folder, **or**
- Open Command Prompt, type `cd ` followed by a space, drag the unzipped folder into the window, press Enter, then type `run.bat` and press Enter.

A menu appears:

```
Bank Account Manager
1) Add, update, or delete accounts
2) List all accounts
3) Look up one account
4) Quit
```

Pick **1** and try account `42`, name `Smith`, balance `1250`, then type `9999` to go back to the menu. Pick **2** to see it listed. Try bad input on purpose, like letters, a negative balance, or the same account twice, to see the validation.

### Running it by hand (for developers)

```bash
javac -d out *.java
cd out
java CreateBankFile                 # add accounts; 9999 to stop
java ReadBankAccountsSequentially   # list every account with a total
java ReadBankAccountsRandomly       # look up one account by number
```

## Sample output

```
Acct  Name        Balance
----  --------  -----------
0042  Smithers  $  2,000.00
----  --------  -----------
1 account(s), total balance $2,000.00
```
