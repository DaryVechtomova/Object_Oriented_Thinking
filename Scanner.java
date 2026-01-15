import java.io.File;

public class Scanner {
    public File scanToMemory() {
        System.out.println("Scanning document...");
        return new File("scanned_doc.pdf");
    }
}
