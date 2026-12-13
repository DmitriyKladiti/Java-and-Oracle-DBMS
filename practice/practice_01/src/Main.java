package src;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        System.out.printf("Print: ");
        int num = in.nextInt();

        System.out.printf("Your number: %d\n", num);
        in.close();

        for (int i = 1; i <= 5; i++) {
            System.out.println("i = " + i);
        }
    }
}