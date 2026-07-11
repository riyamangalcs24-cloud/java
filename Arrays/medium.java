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

// import java.util.*;

// class medium {
//     static int majorityElement(int[] nums) {

//         HashMap<Integer, Integer> map = new HashMap<>();

//         for (int num : nums) {
//             map.put(num, map.getOrDefault(num, 0) + 1);
//         }

//         for (int key : map.keySet()) {
//             if (map.get(key) > nums.length / 2) {
//                 return key;
//             }
//         }

//         return -1;
//     }

//     public static void main(String args[]){
//         int arr[] = {2,2,1,1,1,2,2};
//         System.out.println(majorityElement(arr));
//     }
// }


// public class medium {

//     static int maxSubArraySum(int[] arr) {

//         int sum = 0;
//         int maxSum = Integer.MIN_VALUE;

//         for (int num : arr) {

//             sum += num;

//             if (sum > maxSum) {
//                 maxSum = sum;
//             }

//             if (sum < 0) {
//                 sum = 0;
//             }
//         }

//         return maxSum;
//     }

//     public static void main(String[] args) {

//         int[] arr = {-2, 1, -3, 4, -1, 2, 1, -5, 4};

//         System.out.println(maxSubArraySum(arr));
//     }
// }


// class medium {

//     public int maxProfit(int[] prices) {

//         int minPrice = Integer.MAX_VALUE;
//         int maxProfit = 0;


//         for (int price : prices) {

//             // find minimum buying price
//             if (price < minPrice) {
//                 minPrice = price;
//             }

//             // calculate profit if sold today
//             int profit = price - minPrice;


//             // update maximum profit
//             if (profit > maxProfit) {
//                 maxProfit = profit;
//             }
//         }


//         return maxProfit;
//     }
// }

// import java.util.*;
// class medium{
//     static int[] reArrange(int arr[]){
//         int n = arr.length;
//         int ans[] = new int[n];
//         int posInd = 0;
//         int negInd = 1;
//         for(int i=0;i<n;i++){
//             if(arr[i] > 0){
//                 ans[posInd] = arr[i];
//                 posInd += 2;
//             }
//             else{
//                 ans[negInd] = arr[i];
//                 negInd += 2;
//             }
//         }
//         return ans;
//     }
//     public static void main(String args[]){
//         int arr[] = {1,2,-4,-5};
//         System.out.println(Arrays.toString(reArrange(arr)));
//     }
// }


// import java.util.*;

// class medium {

//     static ArrayList<Integer> leaders(int arr[]) {

//         ArrayList<Integer> ans = new ArrayList<>();

//         for (int i = 0; i < arr.length; i++) {

//             boolean leader = true;

//             for (int j = i + 1; j < arr.length; j++) {

//                 if (arr[j] > arr[i]) {
//                     leader = false;
//                     break;
//                 }
//             }

//             if (leader)
//                 ans.add(arr[i]);
//         }

//         return ans;
//     }

//     public static void main(String args[]) {

//         int arr[] = {4,7,1,0};

//         System.out.println(leaders(arr));
//     }
// }


// class Solution {
//     public void nextPermutation(int[] nums) {

//         int n = nums.length;

//         // Step 1: Find the pivot
//         int i = n - 2;

//         while (i >= 0 && nums[i] >= nums[i + 1]) {
//             i--;
//         }

//         // Step 2: Find the next greater element and swap
//         if (i >= 0) {
//             int j = n - 1;

//             while (nums[j] <= nums[i]) {
//                 j--;
//             }

//             int temp = nums[i];
//             nums[i] = nums[j];
//             nums[j] = temp;
//         }

//         // Step 3: Reverse the remaining part
//         reverse(nums, i + 1, n - 1);
//     }

//     private void reverse(int[] nums, int left, int right) {

//         while (left < right) {
//             int temp = nums[left];
//             nums[left] = nums[right];
//             nums[right] = temp;

//             left++;
//             right--;
//         }
//     }
// }



// import java.util.HashSet;

// public class medium {

//     public static int longestConsecutive(int[] nums) {

//         if (nums.length == 0) {
//             return 0;
//         }

//         HashSet<Integer> set = new HashSet<>();

//         // Store all elements in HashSet
//         for (int num : nums) {
//             set.add(num);
//         }

//         int longest = 0;

//         // Check every number
//         for (int num : set) {

//             // Start only if it's the first element of a sequence
//             if (!set.contains(num - 1)) {

//                 int currentNum = num;
//                 int count = 1;

//                 while (set.contains(currentNum + 1)) {
//                     currentNum++;
//                     count++;
//                 }

//                 longest = Math.max(longest, count);
//             }
//         }

//         return longest;
//     }

//     public static void main(String[] args) {

//         int[] nums = {100, 4, 200, 1, 3, 2};

//         System.out.println(longestConsecutive(nums)); // Output: 4
//     }
// }


