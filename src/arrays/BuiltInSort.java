package arrays;

import java.util.Arrays;

public class BuiltInSort {
    public static void main(String[] args) {
        int [] arr = {10,2,33,4,53,6};
        sort(arr);
        Arrays.sort(arr);
        sort(arr);
    }
    public static void sort( int brr[]){
        for(int i=0 ; i<brr.length ;i++){
            System.out.print(brr[i]+ " ");
        }
        System.out.println();
    }
}
