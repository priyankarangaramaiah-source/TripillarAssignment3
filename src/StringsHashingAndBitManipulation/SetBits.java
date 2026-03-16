import java.util.Scanner;

public class SetBits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        int count = 0;
        int temp = n;

        while(temp > 0) {
            if((temp & 1) == 1) {
                count++;
            }
            temp = temp >> 1;
        }

        System.out.println("Number of set bits in " + n + " is: " + count);
    }
}