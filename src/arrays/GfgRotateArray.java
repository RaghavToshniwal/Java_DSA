package arrays;
import java.util.Scanner;
public class GfgRotateArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {1, 2, 3, 4, 5, 6};
        int n = arr.length;
        System.out.println("Enter the rotating size :");
        int d = sc.nextInt();
        d %= n;
        reverse(arr, 0, d - 1);
        reverse(arr, d, n - 1);
        reverse(arr, 0, n - 1);
    }

    public static void reverse(int[] brr, int i, int j) {
        while (i < j) {
            int temp = brr[i];
            brr[i] = brr[j];
            brr[j] = temp;
            i++;
            j--;
        }
        for (int element : brr) {
            System.out.print(element + " ");
        }
        System.out.println();
    }
}
// Arrays.sort(arr);