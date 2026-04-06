import java.util.*;

public class Q4 {
    public static void main(String[] args) {

        double[] returns = {12, 8, 15};

        Arrays.sort(returns);

        System.out.println("Ascending:");
        for (double r : returns) System.out.print(r + " ");

        System.out.println("\nDescending:");
        for (int i = returns.length - 1; i >= 0; i--)
            System.out.print(returns[i] + " ");
    }
}
