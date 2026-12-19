import java.util.Scanner;
interface Diagnosable {
    String diagnose();
}
interface ClosableRequest {
    void close();
    String status();
}
class PrinterRequest implements Diagnosable, ClosableRequest {
    private final int id;
    private final int severity;
    private String status = "NEW";
    
    PrinterRequest(int id, int severity) {
        this.id = id;
        this.severity = severity;
    }
    
    @Override
    public String diagnose(){
        return switch (severity) {
            case 0, 1, 2, 3 -> "OK";
            case 4, 5, 6, 7 -> "WARNING";
            case 8, 9, 10 -> "CRITICAL";
            default -> "??? - " + severity;
        };
    }
    
    @Override 
    public void close() {
        this.status = "DONE";
    }
    
    @Override
    public String status(){
        return this.status;
    }
    
    public int getId() {
        return this.id;
    }
    
}
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int id = in.nextInt();
        int severity = in.nextInt();
        int closeFlag = in.nextInt();
        PrinterRequest PrR = new PrinterRequest(id, severity);
        System.out.println("ID=" + PrR.getId());
        System.out.println("DIAG=" + PrR.diagnose());
        if (closeFlag == 1) PrR.close(); 
        System.out.println("STATUS=" + PrR.status());
    }
}
