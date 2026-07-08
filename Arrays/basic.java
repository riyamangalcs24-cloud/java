// import java.util.*;
// class basic{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int arr[] = new int[n];
//         for(int i=0;i<n;i++){
//             arr[i] = sc.nextInt();
//         }
//         int max = arr[0];
//         for(int i=0;i<n;i++){
//             if(arr[i] > max){
//                 max = arr[i];
//             }
//         }
//         System.out.println(max+" ");
//     }
// }


// import java.util.*;
// class basic{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int arr[] = new int[n];
//         for(int i=0;i<n;i++){
//             arr[i] = sc.nextInt();
//         }
//         int first = Integer.MIN_VALUE;
//         int second = Integer.MIN_VALUE;
//         for(int i=0;i<n;i++){
//             if(first < arr[i] ){
//                 second = first;
//                 first = arr[i];
//             }
//             else if(arr[i] > second && arr[i] != first){
//                 second = arr[i];
//             }
//         }
//         System.out.println(second+" ");
//     }
// }

// import java.util.*;
// class basic{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int arr[] = new int[n];
//         for(int i=0;i<n;i++){
//             arr[i] = sc.nextInt();
//         }
//         boolean flag = true;
//         for(int i=0;i<n-1;i++){
//             if(arr[i] > arr[i+1]){
//                 flag = false;
//                 break;
//             }
//         }
//         if(flag){
//             System.out.println("Sort");
//         }
//         else{
//             System.out.println("Not sort");
//         }
//     }
// }

// import java.util.*;
// class basic{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int arr[] = new int[n];
//         for(int i=0;i<n;i++){
//             arr[i] = sc.nextInt();
//         }
//         HashSet<Integer,Integer> set = new HashSet<>();
//         for(int num : set){
//             set.add(arr[i]);
//         }
//         for(int num : set){
//             System.out.println(num);
//         }
//     }
// }

// Left rotate array by one
// import java.util.*;
// class basic{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int arr[] = new int[n];
//         for(int i=0;i<n;i++){
//             arr[i] = sc.nextInt();
//         }
//         int first = arr[0];
//         for(int i=0;i<n-1;i++){
//             arr[i] = arr[i+1];
//         }
//         arr[arr.length-1] = first;
//         for(int num : arr){
//             System.out.print(num+" ");
//         }
//     }
// }


// import java.util.*;
// class basic{

//     static void reverse(int arr[], int start, int end){
//         if(start >= end) return;
//         int temp = arr[start];
//         arr[start] = arr[end];
//         arr[end] = temp;

//         reverse(arr,start+1,end-1);
//     }
//     static void rightRotate(int arr[], int k){
//         int n = arr.length;

//         k = k % n;
//         reverse(arr,0,n-1);
//         reverse(arr,0,k-1);
//         reverse(arr,k,n-1);
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int arr[] = new int[n];
//         for(int i=0;i<n;i++){
//             arr[i] = sc.nextInt();
//         }
//         int k = sc.nextInt();
//         rightRotate(arr,k);
//         for(int num : arr){
//             System.out.print(num+" ");
//         }
//     }
// }



// import java.util.*;
// class basic{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int arr[] = new int[n];
//         for(int i=0;i<n;i++){
//             arr[i] = sc.nextInt();
//         }
//         int i=0;
//         int j=0;
//         while(j < arr.length){
//             if(arr[j] != 0){
//                 int temp = arr[i];
//                 arr[i] = arr[j];
//                 arr[j] = temp;
//                 i++;
//             }
//             j++;
//         }
//         for(int num : arr){
//             System.out.println(num);
//         }
//     }
// }


// import java.util.*;
// class basic{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int arr[] = new int[n];
//         for(int i=0;i<n;i++){
//             arr[i] = sc.nextInt();
//         }
//         int target = sc.nextInt();
//         for(int i=0;i<n;i++){
//             if(target == arr[i]){
//                 System.out.println(arr[i]+" at index i = " + i);
//                 return;
//             }
//         }
//     }
// }


// class basic {

//     static int missingNum(int arr[], int start, int end){

//         int exp = (start + end) * (end - start + 1) / 2;

//         int sum = 0;

//         for(int i = 0; i < arr.length; i++){
//             sum += arr[i];
//         }

//         return exp - sum;
//     }

//     public static void main(String args[]){

//         int arr[] = {4,5,7,8};

//         System.out.println(missingNum(arr,4,8));
//     }
// }


// import java.util.*;

// class basic{
//     static ArrayList<Integer> findUnion(int arr1[], int arr2[]){
//         HashSet<Integer> set = new HashSet<>();
//         for(int i=0;i<arr1.length;i++){
//             set.add(arr1[i]);
//         }
//         for(int i=0;i<arr2.length;i++){
//             set.add(arr2[i]);
//         }
//         ArrayList<Integer> ans = new ArrayList<>(set);
//         Collections.sort(ans);
//         return ans;
//     }
//     public static void main(String args[]){
//         int arr1[] = {1,2,2,3,4};
//         int arr2[] = {2,3,5};
//         System.out.println(findUnion(arr1,arr2));
//     }
// }


// class basic{
//     static int maxConsecutiveOne(int arr[]){
//         int count = 0;
//         int max = 0;

//         for(int i=0;i<arr.length;i++){
//             if(arr[i] == 1){
//                 count++;
//                 max = Math.max(max,count);
//             }
//             else{
//                 count = 0;
//             }
//         }
//         return max;
//     }
//     public static void main(String args[]){
//         int arr[] = {1,1,1,0,0,1,1,1,1,0};
//         System.out.println(maxConsecutiveOne(arr));
//     }
// }


// class Solution {
//     static int findSingle(int arr[]) {
//         int xor = 0;

//         for (int i = 0; i < arr.length; i++) {
//             xor = xor ^ arr[i];
//         }

//         return xor;
//     }

//     public static void main(String args[]) {
//         int arr[] = {4, 1, 2, 1, 2};

//         System.out.println(findSingle(arr));
//     }
// }

// import java.util.*;
// class basic{
//     static int longestSubarrayWithSumK(int arr[], int k){
//         int left = 0;
//         int sum = 0;
//         int maxLen = 0;
//         for(int i = 0; i< arr.length;i++){
//             sum += arr[i];

//             while(sum > k){
//                 sum -= arr[left];
//                 left++;
//             }
//             if(sum == k){
//                 maxLen = Math.max(maxLen,i-left+1);
//             }
//         }
//         return maxLen;
//     }
//     public static void main(String args[]){
//         int arr[] = {1,2,1,1,1,3,2};
//         int k = 5;
//         System.out.println(longestSubarrayWithSumK(arr,k));
//     }
// }



// import java.util.HashMap;

// public class Main {

//     public static int longestSubarrayWithSumK(int[] arr, int k) {

//         HashMap<Integer, Integer> map = new HashMap<>();

//         int sum = 0;
//         int maxLen = 0;

//         for (int i = 0; i < arr.length; i++) {

//             sum += arr[i];

//             // If subarray starts from index 0
//             if (sum == k) {
//                 maxLen = i + 1;
//             }

//             // Check if (sum - k) exists
//             if (map.containsKey(sum - k)) {
//                 int len = i - map.get(sum - k);
//                 maxLen = Math.max(maxLen, len);
//             }

//             // Store prefix sum only the first time
//             if (!map.containsKey(sum)) {
//                 map.put(sum, i);
//             }
//         }

//         return maxLen;
//     }

//     public static void main(String[] args) {

//         int[] arr = {10, 5, 2, 7, 1, 9};
//         int k = 15;

//         System.out.println(longestSubarrayWithSumK(arr, k));
//     }
// }

