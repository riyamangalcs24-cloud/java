public class selection{
    public static void main(String args[]){
        int arr[] = {64,25,12,22,11};
        int n = arr.length;
        for(int i=0;i<n-1;i++){
            int minIndex = i;

            for(int j=i+1; j<n;j++){
                if(arr[j] < arr[minIndex]){
                    minIndex = j;
                }
            }
            int temp = arr[minIndex];
            arr[minIndex] = arr[i];
            arr[i] = temp;
        }
        for(int num : arr){
            System.out.println(num);
        }
    }
}


// Time Complexity
// Best case => O(n2)
// avg case => O(n2)
// worst => O(n2)
// Space Complexity => O(1)
// Selection sort is not stable
// In-place sorting algorithm