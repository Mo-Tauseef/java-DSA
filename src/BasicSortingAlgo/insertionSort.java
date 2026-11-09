package BasicSortingAlgo;

public class insertionSort {
    public static void print(int[] arr){
        for(int ele: arr){
            System.out.print(ele+ " ");
        }
        System.out.println();
    }
    public static void swap(int[] arr, int i, int j){
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }
    static void main() {
        int[] arr = {5,3,7,-1,4,9,-3,0};
        int n = arr.length;
        print(arr);
        //insertion Sort
        for(int i=1; i<n; i++){
            int j = i;
            while(j>=1 && arr[j]<arr[j-1]){
                swap(arr, j, j-1);
                j--;
            }
        }
        print(arr);
    }
}
