package string;

import java.util.Scanner;

public class changethevalueofString {
    static void main() {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("enter a no :");
            StringBuilder sb = new StringBuilder(sc.nextLine());
            System.out.println(sb);
            sb.setCharAt(1,'e');
            System.out.println(sb);
        }
    }
}
