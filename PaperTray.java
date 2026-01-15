public class PaperTray {
    private int currentSheets;
    private int maxCapacity;

    public PaperTray(int initial, int max) {
        this.currentSheets = initial;
        this.maxCapacity = max;
    }

    public boolean hasPaper(int amount) {
        return currentSheets >= amount;
    }

    public void reducePaper(int amount) {
        currentSheets -= amount;
    }

    public void refill() {
        currentSheets = maxCapacity;
        System.out.println("Maintenance: Paper tray refilled.");
    }
}
