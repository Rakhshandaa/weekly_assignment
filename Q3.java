import java.util.*;

public class Q3 {
    public static void main(String[] args) {

        int[] arr = {500, 100, 300};

        Arrays.sort(arr);

        System.out.println("Ascending:");
        for (int x : arr) System.out.print(x + " ");

        System.out.println("\nDescending:");
        for (int i = arr.length - 1; i >= 0; i--)
            System.out.print(arr[i] + " ");
    }
}
