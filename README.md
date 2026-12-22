# Bank Account Manager (Java, Random-Access Files)

[![Build and test](https://github.com/rrstepxp/bank-account-manager/actions/workflows/test.yml/badge.svg)](https://github.com/rrstepxp/bank-account-manager/actions/workflows/test.yml)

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

**No install (runs in your browser):** [Open in GitHub Codespaces](https://codespaces.new/rrstepxp/bank-account-manager). When the terminal opens, paste:

```bash
javac -d out *.java && cd out && java CreateBankFile
```

**On your own computer:** requires Java 8 or newer. Copy and paste these lines into your terminal, one at a time. They download the project, compile it, and start it.

**Mac or Linux (Terminal):**

```bash
cd ~/Downloads
curl -L -o bank.zip https://github.com/rrstepxp/bank-account-manager/archive/refs/heads/main.zip
unzip -o bank.zip
cd bank-account-manager-main
javac -d out *.java
cd out
java CreateBankFile
```

**Windows (Command Prompt):**

```bat
cd %USERPROFILE%\Downloads
curl -L -o bank.zip https://github.com/rrstepxp/bank-account-manager/archive/refs/heads/main.zip
tar -xf bank.zip
cd bank-account-manager-main
javac -d out *.java
cd out
java CreateBankFile
```

Try account `42`, name `Smith`, balance `1250`, then type `9999` to stop. Then, from the same `out` folder:

```bash
java ReadBankAccountsSequentially   # list every account with a total
java ReadBankAccountsRandomly       # look up one account by number
```

Try bad input on purpose, like letters, a negative balance, or the same account twice, to see the validation.

## Sample output

```
Acct  Name        Balance
----  --------  -----------
0042  Smithers  $  2,000.00
----  --------  -----------
1 account(s), total balance $2,000.00
```
