package arrays;

public class Negativenumbers {
    public static void main(String[] args) {
        int[] arr = {1, -3, 4, -5, 34, -54};
        for(int i = 0 ; i < arr.length ; i++){
            if ( arr[i] < 0) {
                System.out.print(arr[i]+" ");
            }
        }
    }
}