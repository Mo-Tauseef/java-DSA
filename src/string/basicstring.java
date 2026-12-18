package string;

import java.util.Scanner;

public class basicstring {
    static void main() {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter a name:");
            String str = sc.nextLine();
            System.out.println(str);
        }
    }
}
