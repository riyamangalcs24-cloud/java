// import java.util.*;
// class basic{
//     static void printName(int i, int n){
//         if(i > n){
//             return;
//         }
//         System.out.println("Riya");
//         printName(i+1,n);
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         printName(1,n);
//     }
// }


// import java.util.*;
// class basic{
//     static void printNum(int i , int n){
//         if(i > n){
//             return;
//         }
//         System.out.println(i);
//         printNum(i+1,n);
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         printNum(1,n);
//     }
// }


// import java.util.*;
// class basic{
//     static void printNum(int n){
//         if(n == 0){
//             return;
//         }
//         System.out.println(n);
//         printNum(n-1);
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         printNum(n);
//     }
// }

// import java.util.*;
// class basic{
//     static int sum(int n){
//         if(n == 0){
//             return 0;
//         }
//         return n + sum(n-1);
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int cell = sum(n);
//         System.out.println(cell);
//     }
// }


// import java.util.*;
// class basic{
//     static int fact(int n){
//         if(n <= 1){
//             return 1;
//         }
//         return n * fact(n-1);
//     }
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int cell = fact(n);
//         System.out.println(cell);
//     }
// }

// public class basic {

//     static void reverse(int[] arr, int start, int end) {
//         if (start >= end) {
//             return;
//         }

//         int temp = arr[start];
//         arr[start] = arr[end];
//         arr[end] = temp;

//         reverse(arr, start + 1, end - 1);
//     }

//     public static void main(String[] args) {
//         int[] arr = {1, 2, 3, 4, 5};

//         reverse(arr, 0, arr.length - 1);

//         System.out.print("Reversed Array: ");
//         for (int num : arr) {
//             System.out.print(num + " ");
//         }
//     }
// }

// import java.util.*;
// public class basic {
//     static boolean isPalindrome(String s, int start , int end){
//         if(start >= end){
//             return true;
//         }
//         if(s.charAt(start) != s.charAt(end)){
//             return false;
//         }
//         return isPalindrome(s,start+1,end-1);
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         String str = sc.nextLine();
//         if(isPalindrome(str,0,str.length() - 1)){
//             System.out.println("Palindrome");
//         }
//         else{
//             System.out.println("Not Palindrome");
//         }
//     }
// }


import java.util.*;
class basic{
    static int Fibo(int n){
        if(n == 0){
            return 0;
        }
        if(n == 1){
            return 1;
        }
        return Fibo(n-1) + Fibo(n-2);
    }
    public static void main(String args[]){
        int n = 5;
        // System.out.println(Fibo(n));
        for(int i=0;i<=n;i++){
            System.out.println(Fibo(i)+" ");
        }
    }
}