import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;

public class Main {
    // helper to register account only if account number is unique
    static void registerAccount(Account acc, ArrayList<Account> accounts,
                                HashSet<Long> accountNumbers,
                                HashMap<Long, Account> accountMap) {
        if (accountNumbers.contains(acc.getAccountNumber())) {
            System.out.println("Account already exists: " + acc.getAccountNumber());
        } else {
            accountNumbers.add(acc.getAccountNumber());
            accounts.add(acc);
            accountMap.put(acc.getAccountNumber(), acc);
            System.out.println("Account number registered: " + acc.getAccountNumber());
        }
    }

    // fund transfer between two accounts
    static void transferFunds(HashMap<Long, Account> accountMap,
                              long senderNo, long receiverNo, double amount)
            throws InsufficientBalanceException {

        if (!accountMap.containsKey(senderNo) || !accountMap.containsKey(receiverNo)) {
            System.out.println("Account not found for transfer");
            return;
        }
        if (senderNo == receiverNo) {
            System.out.println("Sender and receiver cannot be the same account");
            return;
        }
        if (Double.isNaN(amount) || Double.isInfinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Transfer amount must be positive");
        }

        Account sender = accountMap.get(senderNo);
        Account receiver = accountMap.get(receiverNo);

        if (amount > sender.getBalance()) {
            throw new InsufficientBalanceException("Insufficient balance");
        }

        sender.transferDebit(amount);
        receiver.transferCredit(amount);
        System.out.println("Transfer successful: " + amount);
    }

    public static void main(String[] args) {

        // ----- Exception Handling part -----
        try {
            Account a = new Account(1234567890L, "ArunKumar", "SBI", "Coimbatore", 10000);
            System.out.println("Generated Password: " + a.generatePassword());

            a.deposit(5000);
            System.out.println("Balance after deposit: " + a.getBalance());

            a.withdraw(2000);
            System.out.println("Balance after withdrawal: " + a.getBalance());

            // trying withdrawal more than balance
            a.withdraw(50000);
        } catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (IllegalStateException e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Banking transaction process completed");
        }

        // invalid input tests
        System.out.println("\n--- Testing Invalid Cases ---");
        try {
            new Account(-1234L, "ArunKumar", "SBI", "Coimbatore", 5000);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            new Account(1002L, "", "SBI", "Coimbatore", 5000);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            new Account(1003L, "ArunKumar", "SBI", "Coimbatore", -500);
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        try {
            Account shortNameAcc = new Account(100005L, "Ana", "SBI", "Coimbatore", 5000);
            shortNameAcc.generatePassword();
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // ----- Collections Activities -----
        ArrayList<Account> accounts = new ArrayList<>();
        HashSet<Long> accountNumbers = new HashSet<>();
        HashMap<Long, Account> accountMap = new HashMap<>();

        // Activity 1 & 2: register 5 accounts and prevent duplicates
        System.out.println("\n--- Activity 1 & 2: Register Accounts ---");
        Account a1 = new Account(101L, "Arun", "SBI", "Coimbatore", 25000);
        Account a2 = new Account(102L, "Priya", "IOB", "Chennai", 35000);
        Account a3 = new Account(103L, "Kumar", "HDFC", "Madurai", 15000);
        Account a4 = new Account(104L, "Divya", "ICICI", "Salem", 40000);
        Account a5 = new Account(105L, "Karthik", "Axis", "Erode", 18000);

        registerAccount(a1, accounts, accountNumbers, accountMap);
        registerAccount(a2, accounts, accountNumbers, accountMap);
        registerAccount(a3, accounts, accountNumbers, accountMap);
        registerAccount(a4, accounts, accountNumbers, accountMap);
        registerAccount(a5, accounts, accountNumbers, accountMap);

        // duplicate account number check
        Account dup = new Account(101L, "ArunDuplicate", "SBI", "Trichy", 10000);
        registerAccount(dup, accounts, accountNumbers, accountMap);

        System.out.println("\nAll Accounts:");
        for (Account acc : accounts) {
            acc.displayDetails();
        }
        System.out.println("Total registered accounts: " + accounts.size());

        System.out.println("\nAccounts with balance > 20000:");
        for (Account acc : accounts) {
            if (acc.getBalance() > 20000) {
                acc.displayDetails();
            }
        }

        // Activity 3: search and delete using HashMap
        System.out.println("\n--- Activity 3: Search Account ---");
        long searchAccNo = 101L;
        if (accountMap.containsKey(searchAccNo)) {
            Account found = accountMap.get(searchAccNo);
            System.out.println("Name: " + found.getName());
            System.out.println("Balance: " + found.getBalance());
        } else {
            System.out.println("Account not found");
        }

        // missing account
        if (accountMap.containsKey(999L)) {
            System.out.println("Name: " + accountMap.get(999L).getName());
        } else {
            System.out.println("Account 999: Account not found");
        }

        // Activity 4: transaction history
        System.out.println("\n--- Activity 4: Transaction History ---");
        System.out.println("Account 103 mini statement:");
        a3.displayLastFiveTransactions();

        a1.deposit(3000);
        try {
            a1.withdraw(1000);
            a1.deposit(2000);
            a1.withdraw(500);
            a1.deposit(1000);
            a1.withdraw(500);
        } catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        }

        // failed withdraw should not be added to history
        try {
            a1.withdraw(90000);
        } catch (InsufficientBalanceException e) {
            System.out.println("Failed withdraw: " + e.getMessage());
        }

        System.out.println("Last 5 transactions of Account 101:");
        a1.displayLastFiveTransactions();

        // LinkedList demo
        System.out.println("\n--- LinkedList Demo ---");
        LinkedList<String> txList = new LinkedList<>();
        txList.add("Deposit 5000");
        txList.add("Withdrawal 2000");
        txList.addFirst("Account Created");
        txList.addLast("Transfer 1000");
        System.out.println(txList);

        // Activity 5: fund transfer
        System.out.println("\n--- Activity 5: Fund Transfer ---");
        System.out.println("Before transfer -> A1: " + a1.getBalance() + ", A3: " + a3.getBalance());
        try {
            transferFunds(accountMap, 101L, 103L, 5000);
            transferFunds(accountMap, 101L, 101L, 1000);
        } catch (InsufficientBalanceException | IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
        System.out.println("After transfer -> A1: " + a1.getBalance() + ", A3: " + a3.getBalance());

        // sort by balance
        System.out.println("\n--- Accounts Sorted by Balance ---");
        accounts.sort((x, y) -> Double.compare(x.getBalance(), y.getBalance()));
        for (Account acc : accounts) {
            acc.displayDetails();
        }

        // delete account 105
        System.out.println("\n--- Delete Account 105 ---");
        if (accountMap.containsKey(105L)) {
            Account rem = accountMap.remove(105L);
            accountNumbers.remove(105L);
            accounts.remove(rem);
            System.out.println("Account 105 deleted");
        } else {
            System.out.println("Account not found");
        }
        System.out.println("Total accounts now: " + accounts.size());
    }
}
