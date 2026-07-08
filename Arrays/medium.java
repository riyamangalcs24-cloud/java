// import java.util.*;
// class medium{
//     static boolean hasPair(int arr[], int target){
//         Arrays.sort(arr);
//         int i=0;
//         int j = arr.length-1;
//         while(i < j){
//             int sum = arr[i] + arr[j];
//             if(sum == target){
//                 return true;
//             }
//             else if(sum < target){
//                 i++;
//             }
//             else{
//                 j--;
//             }
//         }
//         return false;
//     }
//     public static void main(String args[]){
//         int n = 5;
//         int arr[] = {2,6,5,12,11};
//         int target = 15;
//         System.out.println(hasPair(arr,target));
//     }
// }

// import java.util.*;
// class medium{
//     static void sortArr(int arr[]){
//         int low = 0;
//         int mid = 0;
//         int high = arr.length-1;
//         while(mid <= high){
//             if(arr[mid] == 0){
//                 int temp = arr[low];
//                 arr[low] = arr[mid];
//                 arr[mid] = temp;
//                 low++;
//                 mid++;
//             }
//             else if(arr[mid] == 1){
//                 mid++;
//             }
//             else{
//                 int temp = arr[mid];
//                 arr[mid] = arr[high];
//                 arr[high] = temp;
//                 high--;
//             }
//         }
        
//     }
//     public static void main(String args[]) {
//         int arr[] = {2,1,0,2,0,1};
//         sortArr(arr);
//         System.out.println(Arrays.toString(arr));
//     }
// }

