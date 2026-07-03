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