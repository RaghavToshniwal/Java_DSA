package arrays;

public class MinElement {
    public static void main ( String [] args ){
        int [] arr = {23,45,23,5,6,33,78,};
        int min = arr[0] ;
        for(int i= 0 ; i <arr.length ; i++) {
            if (min > arr[i]) {
                min = arr[i];
            }
        }
        System.out.println(min);
    }
}
