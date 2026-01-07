import java.util.Scanner;

public class PallindromeNumber {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a number: ");
        int n= sc.nextInt();
        int original = n;
        int reversed =0;
        while (n > 0) {
            int digit= n%10;
            reversed= reversed * 10+digit;
            n=n/10;
        }
if(original == reversed){
    System.out.println(original+"is a pallindrome");
        }
else{
    System.out.println(original +"is not pallindrome");
}
    }
}
