package arrays;

import java.util.Arrays;

public class ShallowandDeepCopy {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        int[] x = arr ; // Shallow copy
        x[2]= 5 ;
        System.out.println(arr[2] + " " + x[2]);
        int y [] = Arrays.copyOf(arr,arr.length); // Deep copy
        y[2] = 10 ;
        System.out.println( y[2] + " "+ arr[2]);
    }
}
