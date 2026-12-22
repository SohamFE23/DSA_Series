import java.util.Arrays;

public class rotk{
    public static void main(String[] args) {
        int k=4;
        int arr[]={2,4,5,6,9,1};
        int n=arr.length;
        int []nums=new int[n];
        k=k%n;
        for(int i=0;i<n;i++){
            nums[(i+k)%n]=arr[i];
        }
        System.out.println(Arrays.toString(nums));
        

    }
}