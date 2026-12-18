package TwoDimensionalArray;

import java.util.Scanner;

public class InputandOutput {
    static void main() {
        int[][] arr = new int[3][3];
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter array element :");
            for(int i = 0; i < 3; i++){
                for (int j = 0; j < 3; j++) {
                    arr[i][j] = sc.nextInt();

                }
            }
        }
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(arr[i][j]+ " ");
            }
            System.out.println();
        }

    }
}
