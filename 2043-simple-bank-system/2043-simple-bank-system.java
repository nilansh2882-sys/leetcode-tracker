
class Bank {

    long[] balance;

    public Bank(long[] balance) {
        this.balance = balance;
    }

    public boolean transfer(int account1, int account2, long money) {

        // Check whether accounts are valid
        if (account1 < 1 || account1 > balance.length ||
            account2 < 1 || account2 > balance.length) {
            return false;
        }

        // Check sufficient balance
        if (balance[account1 - 1] < money) {
            return false;
        }

        // Transfer money
        balance[account1 - 1] -= money;
        balance[account2 - 1] += money;

        return true;
    }

    public boolean deposit(int account, long money) {

        // Check valid account
        if (account < 1 || account > balance.length) {
            return false;
        }

        // Deposit money
        balance[account - 1] += money;

        return true;
    }

    public boolean withdraw(int account, long money) {

        // Check valid account
        if (account < 1 || account > balance.length) {
            return false;
        }

        // Check sufficient balance
        if (balance[account - 1] < money) {
            return false;
        }

        // Withdraw money
        balance[account - 1] -= money;

        return true;
    }
}
