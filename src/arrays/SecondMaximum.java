package arrays;

public class SecondMaximum {
    public static void main(String[] args) {
        int []arr = {2,3,4,5,6,7,8};
        int max = arr[0];
        int secondmax = arr[0];
        for(int i = 0 ; i < arr.length ; i++){
            if(max <arr[i]){
                max = arr[i];
            }
        }
        System.out.println("Maximum number is : "+ max);
        for(int j = 0 ; j<arr.length ; j++){
            if(arr[j]!= max){
                if(secondmax<arr[j]){
                    secondmax=arr[j];
                }
            }
        }
        System.out.println("Second Maximum number is : "+ secondmax);
    }
}
