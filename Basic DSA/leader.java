import java.util.Arrays;

public class leader {
    public static void main(String[] args) {
        int arr[]={1,7,2,5,1,2,6};
        int n=arr.length;
        int point=n-1;
        System.out.print(arr[point]);
        for(int i=n-2;i>=0;i--){
            if(arr[i]>arr[point]){
                point=i;
                System.out.print(arr[point]);
            }
        }
        
    }
    
}
