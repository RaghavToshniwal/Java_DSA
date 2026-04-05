package arrays;

public class MaxElement {
    public static void main ( String [] args ){
        int [] arr = {23,45,23,5,6,33,78,};
        int max = arr[0] ;
        for(int i= 0 ; i <arr.length ; i++) {
            if (max < arr[i]) {
                max = arr[i];
            }
        }
        System.out.println(max);
    }
}
