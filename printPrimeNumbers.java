import java.util.*;
public class printPrimeNumbers {
    public static boolean isPrime(int n){
        boolean isPrime = true;
        for(int i = 2;i <= Math.sqrt(n);i++){
            if(n % i == 0){
                isPrime = false;
                break;
            }
        }
        return isPrime;
    }

    public static void printPrimes(int range){
        for(int i = 2; i<=range;i++){
            if(isPrime(i) == true){
                System.out.print(i+" ");
            }
        }
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a range: ");
        int a = sc.nextInt();
        printPrimes(a);
    }

}
