#!/bin/sh
# One-step runner for Mac and Linux: compiles, then opens a simple menu.
cd "$(dirname "$0")" || exit 1

if ! command -v javac >/dev/null 2>&1; then
  echo "Java isn't installed. Get the free JDK at https://adoptium.net, then run this again."
  exit 1
fi

javac -d out *.java || exit 1
cd out || exit 1

while true; do
  echo ""
  echo "Bank Account Manager"
  echo "1) Add, update, or delete accounts"
  echo "2) List all accounts"
  echo "3) Look up one account"
  echo "4) Quit"
  printf "Choose 1-4: "
  read -r choice || exit 0
  case "$choice" in
    1) java CreateBankFile ;;
    2) java ReadBankAccountsSequentially ;;
    3) java ReadBankAccountsRandomly ;;
    4) exit 0 ;;
    *) echo "Please enter 1, 2, 3, or 4." ;;
  esac
done
