import java.util.ArrayList;

public class Account {
    private long accno;
    private String accName;
    private String bankName;
    private String branch;
    private double balance;

    private ArrayList<Transaction> transactions = new ArrayList<>();

    public Account(long accno, String accName, String bankName, String branch, double balance) {
        if (accno <= 0) {
            throw new IllegalArgumentException("Account number must be greater than zero");
        }
        if (accName == null || accName.trim().isEmpty()) {
            throw new IllegalArgumentException("Account holder name must not be null or blank");
        }
        if (bankName == null || bankName.trim().isEmpty()) {
            throw new IllegalArgumentException("Bank name must not be null or blank");
        }
        if (branch == null || branch.trim().isEmpty()) {
            throw new IllegalArgumentException("Branch must not be null or blank");
        }
        if (Double.isNaN(balance) || Double.isInfinite(balance) || balance < 0) {
            throw new IllegalArgumentException("Initial balance must not be negative");
        }

        this.accno = accno;
        this.accName = accName;
        this.bankName = bankName;
        this.branch = branch;
        this.balance = balance;
    }

    public long getAccountNumber() {
        return accno;
    }

    public String getName() {
        return accName;
    }

    public String getBankName() {
        return bankName;
    }

    public String getBranch() {
        return branch;
    }

    public double getBalance() {
        return balance;
    }

    public void setAccountNumber(long accno) {
        if (accno <= 0) {
            throw new IllegalArgumentException("Account number must be greater than zero");
        }
        this.accno = accno;
    }

    public void setName(String accName) {
        if (accName == null || accName.trim().isEmpty()) {
            throw new IllegalArgumentException("Account holder name must not be null or blank");
        }
        this.accName = accName;
    }

    public void setBankName(String bankName) {
        if (bankName == null || bankName.trim().isEmpty()) {
            throw new IllegalArgumentException("Bank name must not be null or blank");
        }
        this.bankName = bankName;
    }

    public void setBranch(String branch) {
        if (branch == null || branch.trim().isEmpty()) {
            throw new IllegalArgumentException("Branch must not be null or blank");
        }
        this.branch = branch;
    }

    public void setBalance(double balance) {
        if (Double.isNaN(balance) || Double.isInfinite(balance) || balance < 0) {
            throw new IllegalArgumentException("Balance must not be negative");
        }
        this.balance = balance;
    }

    public String generatePassword() {
        if (accName == null || accName.trim().length() < 4) {
            throw new IllegalStateException("Account name must contain at least 4 characters");
        }
        if (branch == null || branch.trim().length() < 2) {
            throw new IllegalStateException("Branch must contain at least 2 characters");
        }
        if (accno <= 0) {
            throw new IllegalStateException("Account number is invalid");
        }

        String lastFourDigits = String.format("%04d", accno % 10000);
        return accName.trim().substring(0, 4).toUpperCase()
                + lastFourDigits
                + branch.trim().substring(0, 2).toUpperCase();
    }

    public void deposit(double amount) {
        if (Double.isNaN(amount) || Double.isInfinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Invalid deposit amount");
        }
        balance = balance + amount;
        transactions.add(new Transaction("Deposit", amount));
    }

    public void withdraw(double amount) throws InsufficientBalanceException {
        if (Double.isNaN(amount) || Double.isInfinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Invalid withdrawal amount");
        }
        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient balance");
        }
        balance = balance - amount;
        transactions.add(new Transaction("Withdrawal", amount));
    }

    // used during fund transfer
    void transferDebit(double amount) throws InsufficientBalanceException {
        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient balance");
        }
        balance = balance - amount;
        transactions.add(new Transaction("Transfer Sent", amount));
    }

    void transferCredit(double amount) {
        balance = balance + amount;
        transactions.add(new Transaction("Transfer Received", amount));
    }

    public void displayTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions available");
            return;
        }
        for (Transaction t : transactions) {
            t.displayTransaction();
            System.out.println("----------------");
        }
    }

    public void displayLastFiveTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions available");
            return;
        }
        int start = Math.max(0, transactions.size() - 5);
        for (int i = start; i < transactions.size(); i++) {
            transactions.get(i).displayTransaction();
            System.out.println("----------------");
        }
    }

    public void displayDetails() {
        System.out.println(accno + " | " + accName + " | " + bankName + " | " + branch + " | " + balance);
    }
}
