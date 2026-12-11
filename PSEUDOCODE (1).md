# ATM Project, Week 1: Algorithms and Pseudocode

## Design notes
- `HasMenu` (interface): `menu()` returns text, `start()` runs the loop.
- `Input` is a small helper holding one shared Scanner. It is not in the UML. I added it so all classes read from System.in safely.
- `SavingsAccount` inherits everything from `CheckingAccount` and adds an interest rate.
- `Customer` has-a checking and has-a savings account and is-a `User`.

## Input
readLine: if no more input, return null; else return next line, trimmed
readInt: line = readLine(); if null return 0 (quit); try parse int; on failure return -1

## CheckingAccount
constructor(): balance = 0
constructor(b): balance = b
getBalanceString: return balance formatted as "$" + 2 decimal places
getDouble (private):
  line = readLine
  if line is null, return 0
  try parse double; on failure return 0
checkBalance:
  print "Checking balance..."
  print "Current balance: " + getBalanceString
makeDeposit:
  print "Making a deposit..."; prompt "How much to deposit?"
  amount = getDouble
  if amount <= 0: print error
  else balance = balance + amount
  print "New balance: ..."
makeWithdrawal:
  print "Making a withdrawal..."; prompt "How much to withdraw?"
  amount = getDouble
  if amount <= 0: print error
  else if amount > balance: print "Insufficient funds"
  else balance = balance - amount
  print "New balance: ..."
menu: return text of the 4 options
start:
  print account name
  repeat:
    print menu; choice = readInt
    0 -> stop; 1 -> checkBalance; 2 -> makeDeposit; 3 -> makeWithdrawal; else -> print "choose 0-3"
  until choice == 0

## SavingsAccount (extends CheckingAccount)
constructors: call super(balance); set interestRate (default 0.01)
getAccountName: return "Savings Account" (override so start() prints the right title)
calcInterest: balance = balance + balance * interestRate
getInterestRate / setInterestRate: plain getter and setter

## User (abstract)
login():
  prompt user name; prompt PIN
  result = login(name, pin)
  print "Login Successful" or "Login failed"; return result
login(name, pin): return (name equals userName) AND (pin equals PIN)
getReport: abstract, implemented by subclasses

## Customer (extends User)
constructor(): call Customer("Alice", "0000")
constructor(name, pin): super(name, pin); create new checking and savings accounts
menu: return text of the 4 options
start:
  repeat:
    print menu; choice = readInt
    0 -> stop; 1 -> checking.start(); 2 -> savings.start(); 3 -> changePin(); else -> print error
  until choice == 0
changePin:
  prompt for new PIN
  if PIN is non-empty and all digits: setPIN; print confirmation
  else print error and leave PIN unchanged
getReport: return name plus checking and savings balances on one line
main: create Alice; if login() succeeds, start()

## Extras beyond the spec (Pushing the Envelope)
- Rejecting negative or zero deposits and overdrafts
- Digit-only check when changing the PIN
- Shared `Input` class to avoid Scanner bugs
