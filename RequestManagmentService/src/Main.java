
public class Main {
    public static void main(String[] args) {
        Customer anna = new Customer(1, "Anna");
        Customer max = new Customer(2, "Max", "1234567890");
//        Request first = new Request(101, "Laptop repair", anna);
//        Request second = new Request(102, "Install Java", anna);
//        Request third = new Request(103, "Check network", max);

        System.out.println(anna.describe(true));
        System.out.println("Phone updated: " + anna.setPhone("9876543210"));
        System.out.println("Phone updated: " + anna.setPhone("abc"));
        System.out.println(first.describe(true));
        System.out.println(second.describe(true));
        System.out.println(third.describe());


        System.out.println("Skip: " + first.changeStatus(Request.DONE));
        System.out.println("Start: "
                + first.changeStatus(Request.IN_PROGRESS));
        System.out.println("Finish: "
                + first.changeStatus(Request.DONE));
        System.out.println(first.describe());
        System.out.println(second.describe());
    }
}
