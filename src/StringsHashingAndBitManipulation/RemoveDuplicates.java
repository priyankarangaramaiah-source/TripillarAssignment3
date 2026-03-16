import java.util.Scanner;

public class RemoveDuplicates {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        boolean[] seen = new boolean[256]; // ASCII characters
        StringBuilder result = new StringBuilder();

        for(int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if(!seen[ch]) {
                result.append(ch);
                seen[ch] = true;
            }
        }

        System.out.println("String after removing duplicates: " + result.toString());
    }
}