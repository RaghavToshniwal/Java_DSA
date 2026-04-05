package arrays;

public class PassingArray {
    public static void main (String [] args){
        int [] arr = {1,2,4,4,5,};
        System.out.println(arr[2]);
        change(arr);
        System.out.println(arr[2]);

    }
    public static void change (int [] brr){
        brr[2] = 2 ;
    }
}
