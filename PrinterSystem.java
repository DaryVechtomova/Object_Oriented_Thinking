public class PrinterSystem {
    private String state;
    private String location;

    private PaperTray paperTray;
    private TonerCartridge toner;
    private Scanner scanner;
    private PaymentModule paymentModule;

    public PrinterSystem(String location) {
        this.location = location;
        this.state = "IDLE";
        this.paperTray = new PaperTray(100, 500);
        this.toner = new TonerCartridge(100.0);
        this.scanner = new Scanner();
        this.paymentModule = new PaymentModule();
    }

    public boolean login(String studentID) {
        System.out.println("User " + studentID + " logged into printer at " + location);
        return true;
    }

    public boolean checkResources() {
        if (toner.isLow()) {
            notifyAdmin("Toner is low!");
            return false;
        }
        return true;
    }

    public void notifyAdmin(String message) {
        System.out.println("ALERT SENT TO ADMIN: " + message);
    }

    public void printFile(PrintJob job, UserAccount user) {
        this.state = "PRINTING";
        System.out.println("Processing: " + job.getCostDetails());

        if (!checkResources() || !paperTray.hasPaper(job.getPageCount())) {
            System.out.println("Error: Not enough resources.");
            this.state = "ERROR";
            return;
        }

        double cost = paymentModule.calculateCost(job);
        if (!paymentModule.processPayment(user, cost)) {
            System.out.println("Error: Insufficient funds.");
            this.state = "IDLE";
            return;
        }

        paperTray.reducePaper(job.getPageCount());
        toner.useInk(job.getPageCount() * 0.1);
        System.out.println("Success! Document printed.");
        this.state = "IDLE";
    }

    public void scanDocument() {
        scanner.scanToMemory();
        System.out.println("Scan complete.");
    }

    public static void main(String[] args) {
        PrinterSystem printer = new PrinterSystem("Library Hall 1");
        UserAccount student = new UserAccount("S12345", 5.00, "student@uni.edu");

        PrintJob job1 = new PrintJob("Thesis.pdf", 20, false);
        printer.login("S12345");
        printer.printFile(job1, student);

        System.out.println("-----------------");

        printer.scanDocument();
    }
}
