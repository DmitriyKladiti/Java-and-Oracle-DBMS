import java.util.Scanner;
interface Diagnosable {    
    public int diagnosticCost(); 
}
class ComputerRequest implements Diagnosable {
    private final int minutes;
    private final int rate;
    
    ComputerRequest(int minutes, int rate){
        this.minutes = minutes;
        this.rate = rate;
    }
    
    @Override
    public int diagnosticCost() {
        return this.minutes * this.rate;
    }
}
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int minutes = in.nextInt();
        int rate = in.nextInt();
        ComputerRequest compReq = new ComputerRequest(minutes, rate);
        System.out.print(compReq.diagnosticCost());
    }
}
