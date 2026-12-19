import java.util.Scanner;
abstract class Request {
    private final int id;
    
    Request(int id) {
        this.id = id;
    }
    
    int getId() {
        return id;
    }
    
}
interface Billable {
    int cost();
    int requestId();
    
    default String report() {
        return "ID=" + requestId() + ";COST=" + cost();
    }
}
class ComputerRequest extends Request implements Billable {
    private final int units;
    
    ComputerRequest(int id, int units) {
        super(id);
        this.units = units;
    }
    
    @Override
    public int cost() {
        return 100 + 20 * units;
    }
    
    @Override
    public int requestId() {
        return getId();
    }
    
}
class PrinterRequest extends Request implements Billable {
    private final int units;
    
    PrinterRequest(int id, int units) {
        super(id);
        this.units = units;
    }
    
    @Override
    public int cost() {
        return 80 + 10 * units;
    }
    
    @Override
    public int requestId() {
        return getId();
    }
    
}
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        Billable[] requests = new Billable[n];
        
        for(int i = 0; i < n ; ++i) {
            String type = in.next();
            int id = in.nextInt();
            int units = in.nextInt();
            
            if("C".equals(type)) {
                requests[i] = new ComputerRequest(id, units);
                System.out.println(requests[i].report());
            }
            if("P".equals(type)) {
                requests[i] = new PrinterRequest(id, units);
                System.out.println(requests[i].report());
            }
        } 
        
        int total = 0;
        for(Billable req: requests) {
            total += req.cost();
        }
        System.out.println("TOTAL=" + total);        
        
    }
}
