import java.util.*;

public class Q5 {
    public static void main(String[] args) {

        String[] arr = {"accA", "accB", "accB", "accC"};
        String target = "accB";

        // Linear Search
        for (int i = 0; i < arr.length; i++) {
            if (arr[i].equals(target)) {
                System.out.println("Found at index: " + i);
                break;
            }
        }

        // Binary Search
        int index = Arrays.binarySearch(arr, target);
        System.out.println("Binary index: " + index);
    }
}

