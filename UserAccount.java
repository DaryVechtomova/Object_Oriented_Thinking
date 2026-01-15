class UserAccount {
    private String studentID;
    private double balance;
    private String email;

    public UserAccount(String id, double balance, String email) {
        this.studentID = id;
        this.balance = balance;
        this.email = email;
    }

    public double getBalance() {
        return balance;
    }

    public boolean deductBalance(double amount) {
        if (balance >= amount) {
            balance -= amount;
            System.out.println("DEBUG: Charged $" + amount + ". New balance: $" + balance);
            return true;
        }
        return false;
    }
}
