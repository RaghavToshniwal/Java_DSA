package arrays;

public class Gfg0and1 {
    public static void main(String[] args) {
        int arr [] = {1,0,1,0,1,1,0,1,0};
        int n = arr.length ;
        int i = 0 , j = n-1 ;
        while(i<j){
            if(arr[i]==0)i++;
            else if (arr[j]==1)j--;
            else if (arr[i]==1 && arr[j]==0){
                arr[i]=0 ;
                arr[j]=1;
                i++;
                j--;
            }
        }
        for(int element :arr){
            System.out.print(element + " ");
        }
    }
}
 /*   public static void main(String[] args) {
        int arr [] = {1,0,1,0,0,0,1,1,1,0,1,0};
        int one = 0 ;
        int zero = 0 ;
        for(int element : arr ){
            if(element==1)
                one++;
                else
                    zero++;
        }
        for(int i = 0 ; i<zero; i++){
            arr[i] = 0;
        }
        for(int i = zero ; i<arr.length; i++){
            arr[i] = 1;
        }
        for(int element : arr){
            System.out.print(element + " ");
        }
    }
}

  */
