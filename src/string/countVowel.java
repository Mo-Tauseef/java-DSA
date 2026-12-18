package string;

import java.util.Scanner;

public class countVowel {
    static void main() {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter a string :");
            String s = sc.nextLine();
            int n = s.length();
            int count = 0;
            for (int i = 0; i < n; i++) {
                char ch = s.charAt(i);
                if (isVowel(ch))
                    count++;
            }
            System.out.println(count);
        }
    }

    public static boolean isVowel(char ch) {
        return (ch == 'a' || ch == 'A' || 
                ch == 'e' || ch == 'E' || 
                ch == 'i' || ch == 'I' || 
                ch == 'o' || ch == 'O' || 
                ch == 'u' || ch == 'U' 
            );
         
    }
}
