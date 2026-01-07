import java.util.Scanner;

public class PrimeNumber {
    //public static void main(String[] args) {
       // Scanner sc = new Scanner(System.in);
       // System.out.print("Enter a number: ");
       // int n = sc.nextInt();

        //if (n <= 1) {
           // System.out.println(n + " is not a prime number.");
       // } else {
            //boolean isPrime = true; // assume number is prime

            // check all numbers from 2 to n-1
            //for (int i = 2; i < n; i++) {
                //if (n % i == 0) { // if divisible by i
                   // isPrime = false; // then it's not prime
                   // break; // no need to check further
              //  }
          //  }

           // if (isPrime) {
               // System.out.println(n + " is a prime number.");
           // } else {
            //    System.out.println(n + " is not a prime number.");
           // }}}
           public static void main(String[] args) {
               Scanner sc = new Scanner(System.in);
               System.out.print("Enter a number: ");
               int n = sc.nextInt();

               if (n <= 1) {
                   System.out.println(n + " is not a prime number.");
               } else {
                   int i;
                   for (i = 2; i < n; i++) {
                       if (n % i == 0) {
                           System.out.println(n + " is not a prime number.");
                           break; // stop the loop because we found a divisor
                       }
                   }
                   if (i == n) { // if loop completed without break
                       System.out.println(n + " is a prime number.");
                   }
               }
           }
}
