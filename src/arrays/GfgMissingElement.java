package arrays;

public class GfgMissingElement {
    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 5, 6, 7, 8};
        int n = arr.length+1;
        int sum = n*(n+1)/2;
        int sumArray = 0 ;
        for(int element : arr){
            sumArray += element ;
        }
        System.out.println( sum - sumArray);
    }
}
