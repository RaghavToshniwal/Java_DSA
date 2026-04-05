package arrays;
import java.util.Scanner ;
public class GfgLinearSearchElement {
    public static void main (String [] args ){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the element you want to search :");
        int x = 0 ;
        int n = sc.nextInt();
        int[] arr = {12,34,5,63,2,4,6};
        for(int i = 0 ; i<arr.length ; i++){
            if(n==arr[i]){
               x = 1 ;
               break ;
            }
        }
        if(x==1){
            System.out.println("Yes element " + n + " resides in our array");
        }else{
            System.out.println("No element "+ n + " is not a part of our array");
        }
    }
}
