import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class rearrangebysign {
    public static void main(String[] args) {
        int num[]={2,4,5,-1,-4,-5};
        List<Integer> positive= new ArrayList<>();
        List<Integer> negative=new ArrayList<>();
        int []arr=new int[num.length];

        for(int n:num){
            if(n>=0){
                positive.add(n);
            }
            else{
                negative.add(n);
            }       
        }
        System.out.println(positive);
        System.out.println(negative);
        int p=0;
        int n=0;
        for(int i=0;i<num.length;i++){
            if(i%2==0){
                arr[i]=positive.get(p++);
            }
            else{
                arr[i]=negative.get(n++);
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}
