public class c13 {
    public static void main(String args[]){
        int a=4;
        for(int i=1;i<=a;i++){
            int sum= i*(i-1)/2 +1;

            for(int j=1;j<=i;j++){
                System.out.print(sum);
                sum++;
            }
            System.out.println();
        }        
    }
}
