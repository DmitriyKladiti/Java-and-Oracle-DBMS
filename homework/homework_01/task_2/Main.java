import java.util.Scanner;
interface Estimable {
    int estimateMinutes();
}
class ComputerRequest implements Estimable {
    private int units;
    
    ComputerRequest(int units) {
        this.units = units;
    }
    
    @Override
    public int estimateMinutes(){
        return 10 + 3 * units;
    }
}
class PrinterRequest implements Estimable {
    private int units;
    
    PrinterRequest(int units) {
        this.units = units;
    }
    
    @Override
    public int estimateMinutes() {
        return 5 + 2 * units;    
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        Estimable[] requests = new Estimable[n];
        for (int i = 0; i < n; i++) {
            String type = in.next();
            int units = in.nextInt();
            if ("C".equals(type)) {
                requests[i] = new ComputerRequest(units);
                System.out.println(requests[i].estimateMinutes());
            }
            if ("P".equals(type)) {
                requests[i] = new PrinterRequest(units);
                System.out.println(requests[i].estimateMinutes());
            }
        }
        int total = 0;
        for(Estimable request : requests) {
            total += request.estimateMinutes();
        }
        System.out.println("TOTAL=" + total);
    }
}
