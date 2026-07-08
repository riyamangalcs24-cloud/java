// Time Complexity
// Best case => O(n)
// AVG csde => O(n2)
// worst case => O(n2)
// Space complexity => O(1)
// insertion sort is stable


class insertion{
    public static void main(String args[]){
        int arr[] = {12,11,13,5,6};
        for(int i=1;i<arr.length;i++){
            int current = arr[i];
            int j = i - 1;

            while(j >= 0 && arr[j] > current){
                arr[j+1] = arr[j];
                j--;
            }
            arr[j+1] = current;
        }

        for(int num : arr){
            System.out.println(num);
        }
    }
}

public class RecursiveInsertionSort {

    static void insertionSort(int[] arr, int n) {

        // Base case
        if (n <= 1)
            return;

        // Sort first n-1 elements
        insertionSort(arr, n - 1);

        // Insert last element at correct position
        int last = arr[n - 1];
        int j = n - 2;

        while (j >= 0 && arr[j] > last) {
            arr[j + 1] = arr[j];
            j--;
        }

        arr[j + 1] = last;
    }

    public static void main(String[] args) {

        int[] arr = {5, 2, 4, 6, 1, 3};

        insertionSort(arr, arr.length);

        for (int num : arr) {
            System.out.print(num + " ");
        }
    }
}