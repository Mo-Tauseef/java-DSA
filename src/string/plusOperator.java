package string;

import java.util.Scanner;

public class plusOperator {
    static void main() {
try (//        System.out.println("abc"+10+20);
        Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter a number :");
            int n = sc.nextInt();
            String s = "" + n;
            System.out.println(s);
        }
    }
}
