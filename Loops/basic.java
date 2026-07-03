// import java.util.*;
// class basic{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int count = 0;
//         while(n > 0){
//             count++;
//             n /= 10;
//         }
//         System.out.println(count);
//     }
// }

// import java.util.*;
// class basic{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int rev = 0;
//         while(n > 0){
//             int ld = n % 10;
//             rev = rev * 10 + ld;
//             n /= 10;
//         }
//         System.out.println(rev);
//     }
// }

// import java.util.*;
// class basic{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int rev = 0;
//         int o = n;
//         while(n != 0){
//             int ld = n % 10;
//             rev = rev * 10 + ld;
//             n /= 10;
//         }
//         n = o;
//         if(rev == n){
//             System.out.println("Palindrome");
//         }
//         else{
//             System.out.println("Not Palindrome");
//         }
//     }
// }

// import java.util.*;
// class basic{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int b = sc.nextInt();
//         while(b != 0){
//             int temp = b;
//             b = a % b;
//             a = temp;
//         }
//         System.out.println(a);
//     }
// }

// import java.util.*;
// class basic{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         for(int i=1;i<=n;i++){
//             if(n % i == 0){
//                 System.out.println(i+" ");
//             }
//         }
//     }
// }


// import java.util.*;
// class basic{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         int digit = String.valueOf(n).length();
//         int sum = 0;
//         int o = n;
//         while(n != 0){
//             int ld = n % 10;
//             sum += Math.pow(ld,digit);
//             n /= 10;
//         }
//         if(sum == o){
//             System.out.println("Armstrong Number");
//         }
//         else{
//             System.out.println("Not");
//         }
//     }
// }

// import java.util.*;
// class basic{
//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         boolean flag = true;
//         for(int i=2;i<=Math.sqrt(n);i++){
//             if(n % i == 0){
//                 flag = false;
//                 break;
//             }
//         }
//         if(flag){
//             System.out.print("Prime");
//         }
//         else{
//             System.out.println("Not");
//         }
//     }
// }