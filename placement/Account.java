class Account {

    String owner;
    double balance;
    String log = "";

    Account(String owner, double balance) {
        this.owner = owner;
        this.balance = balance;
    }

    void transfer(double amount, Account to) {
        transfer(amount, to, "Transfer", false);
    }

    void transfer(double amount, Account to, String remark) {
        transfer(amount, to, remark, false);
    }

    void transfer(double amount, Account to, boolean notifyBySms) {
        transfer(amount, to, "Transfer", notifyBySms);
    }

    void transfer(Account to, double amount) {
        transfer(amount, to, "Transfer", false);
    }

    private void transfer(double amount, Account to,
                          String remark, boolean notifyBySms) {

        if (amount <= 0)
            throw new IllegalArgumentException("Amount must be positive");

        if (balance < amount)
            throw new IllegalStateException("Insufficient balance");

        balance -= amount;
        to.balance += amount;

        String message = owner + " transferred " + amount +
                " to " + to.owner + " (" + remark +
                "), SMS=" + notifyBySms;

        log += message + "\n";

        System.out.println(message);
    }

    public static void main(String[] args) {

        Account a = new Account("Anu", 1000);
        Account b = new Account("Bala", 200);

        a.transfer(100, b);
        a.transfer(50, b, "Fees");
        a.transfer(25, b, true);
        a.transfer(b, 10);

        System.out.println("Balances: " + a.balance + ", " + b.balance);
    }
}