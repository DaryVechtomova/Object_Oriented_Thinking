public class PrintJob {
    private String fileName;
    private int pageCount;
    private boolean isColor;

    public PrintJob(String fileName, int pages, boolean isColor) {
        this.fileName = fileName;
        this.pageCount = pages;
        this.isColor = isColor;
    }

    public String getCostDetails() {
        return fileName + " (" + pageCount + " pages, " + (isColor ? "Color" : "B&W") + ")";
    }

    public int getPageCount() { return pageCount; }
    public boolean isColor() { return isColor; }
}
