public class TonerCartridge {
    private double inkLevelPercent;

    public TonerCartridge(double level) {
        this.inkLevelPercent = level;
    }

    public boolean isLow() {
        return inkLevelPercent < 5.0;
    }

    public void replaceCartridge() {
        this.inkLevelPercent = 100.0;
        System.out.println("Maintenance: Toner replaced.");
    }

    // Helper to simulate usage
    public void useInk(double amount) {
        this.inkLevelPercent -= amount;
    }
}
