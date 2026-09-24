import java.util.Scanner;

public class TC1_LinearSearch {
    public static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) return i;
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {8, 61, 2, 3, 4, 0};
        int target = sc.nextInt();
        int index = linearSearch(arr, target);
        System.out.println(index == -1 ? "Not Found" : "Found at index " + index);
    }
}
