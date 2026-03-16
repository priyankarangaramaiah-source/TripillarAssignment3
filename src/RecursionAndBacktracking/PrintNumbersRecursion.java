import java.util.Scanner;

public class PrintNumbersRecursion {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        System.out.println("Numbers from 1 to " + n + ":");
        printNumbers(n);
    }

    public static void printNumbers(int n) {
        if(n == 0) {
            return; // base case
        }
        printNumbers(n - 1); // recursive call
        System.out.print(n + " ");
    }
}