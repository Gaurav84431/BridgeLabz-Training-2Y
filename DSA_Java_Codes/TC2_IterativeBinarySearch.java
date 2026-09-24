import java.util.Scanner;

public class TC2_IterativeBinarySearch {
    public static int binarySearch(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target) return mid;
            if (arr[mid] < target) left = mid + 1;
            else right = mid - 1;
        }

        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {0, 2, 3, 4, 8, 61};
        int target = sc.nextInt();
        int index = binarySearch(arr, target);
        System.out.println(index == -1 ? "Not Found" : "Found at index " + index);
    }
}
