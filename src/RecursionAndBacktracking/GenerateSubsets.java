import java.util.ArrayList;
import java.util.Scanner;

public class GenerateSubsets {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        int[] arr = new int[n];
        System.out.println("Enter the elements:");
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.println("All subsets:");
        generateSubsets(arr, 0, new ArrayList<Integer>());
    }

    public static void generateSubsets(int[] arr, int index, ArrayList<Integer> current) {
        if(index == arr.length) {
            System.out.println(current);
            return;
        }

        // Include arr[index]
        current.add(arr[index]);
        generateSubsets(arr, index + 1, current);

        // Exclude arr[index]
        current.remove(current.size() - 1);
        generateSubsets(arr, index + 1, current);

    }
}