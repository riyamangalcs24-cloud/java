// import java.util.*;
// public class Bubble{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int arr[] = new int[n];
//         for(int i=0;i<n;i++){
//             arr[i] = sc.nextInt();
//         }
//         for(int i=0;i<n-1;i++){
//             for(int j=0;j<n-i-1;j++){
//                 if(arr[j] > arr[j+1]){
//                     int temp = arr[j];
//                     arr[j] = arr[j+1];
//                     arr[j+1] = temp;
//                 }
//             }
//         }
//         for(int num : arr){
//             System.out.println(num);
//         }
//     }
// }



public class RecursiveBubbleSort {

    static void bubbleSort(int[] arr, int n) {

        // Base case
        if (n == 1)
            return;

        // One pass
        for (int i = 0; i < n - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                int temp = arr[i];
                arr[i] = arr[i + 1];
                arr[i + 1] = temp;
            }
        }

        // Recursive call for remaining array
        bubbleSort(arr, n - 1);
    }

    public static void main(String[] args) {

        int[] arr = {5, 1, 4, 2, 8};

        bubbleSort(arr, arr.length);

        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}
// // TIME COMPLEXITY

// BEST CASE => o(N)
// average CASE => O(N2)
// Worst Case => O(n2)
// Bubble sort is stable
// Space Complexity => O(1)