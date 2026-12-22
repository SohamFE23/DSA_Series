import java.util.Arrays;

public class union {
    public static void main(String[] args) {
        int num1[]={1,2,3,4,5};
        int num2[]={2,3,8,9};
        int []merged=new int[num1.length+num2.length];

        System.arraycopy(num1, 0, merged, 0, num1.length);
        System.arraycopy(num2, 0, merged, num1.length, num2.length);
        int n=merged.length;
        for (int i = 0; i < n - 1; i++) {
            int min = i;
            for (int j = i + 1; j < n; j++) {
                if (merged[j] < merged[min]) {
                    min = j;
                }
            }
            if (min != i) {
                int temp = merged[min];
                merged[min] = merged[i];
                merged[i] = temp;
            }
        }
        System.out.println(Arrays.toString(merged));
        int k=0;
        for(int i=0;i<merged.length;i++){

            if(merged[i]!=merged[k]){
                k++;
                merged[k]=merged[i];
            }
        }
        int[] result = Arrays.copyOfRange(merged, 0, k + 1);
        System.out.println(Arrays.toString(result));


    }
    
}
