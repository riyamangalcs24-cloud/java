// public class BasicHashing {
//     public static void main(String[] args) {

//         int[] arr = {1, 2, 2, 3, 1, 4};

//         // hash array (size based on max element)
//         int[] hash = new int[10];

//         // preprocessing (storing frequency)
//         for (int i = 0; i < arr.length; i++) {
//             hash[arr[i]]++;
//         }

//         // queries
//         System.out.println("Frequency of 1: " + hash[1]);
//         System.out.println("Frequency of 2: " + hash[2]);
//         System.out.println("Frequency of 3: " + hash[3]);
//         System.out.println("Frequency of 4: " + hash[4]);
//     }
// }

// import java.util.*;
// class basic{
//     public static void main(String args[]){
//         int arr[] = {1,2,2,3,1,4};
//         HashMap<Integer, Integer> map = new HashMap<>();
//         for(int num : arr){
//             map.put(num,map.getOrDefault(num,0)+1);
//         }
//         for(int key : map.keySet()){
//             System.out.println(key + " " + map.get(key));
//         }
//     }
// }

// import java.util.HashMap;

// public class HighestFrequency {
//     public static void main(String[] args) {

//         int[] arr = {1, 2, 2, 3, 1, 4, 2};

//         HashMap<Integer, Integer> map = new HashMap<>();

//         // Step 1: Count frequency
//         for (int num : arr) {
//             map.put(num, map.getOrDefault(num, 0) + 1);
//         }

//         // Step 2: Find max frequency element
//         int maxFreq = 0;
//         int result = -1;

//         for (int key : map.keySet()) {
//             if (map.get(key) > maxFreq) {
//                 maxFreq = map.get(key);
//                 result = key;
//             }
//         }

//         System.out.println("Highest occurring element: " + result);
//         System.out.println("Frequency: " + maxFreq);
//     }
// }

