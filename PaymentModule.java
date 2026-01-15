public class PaymentModule {
    public double calculateCost(PrintJob job) {
        double pricePerPage = job.isColor() ? 0.50 : 0.10;
        return job.getPageCount() * pricePerPage;
    }

    public boolean processPayment(UserAccount user, double amount) {
        return user.deductBalance(amount);
    }
}
