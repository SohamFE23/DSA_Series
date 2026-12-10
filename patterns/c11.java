public class c11 {
    public static void main(String args[]){
        int a=4;
        for(int i=a; i>0; i--){
            for(int j=1; j<=i; j++){
                if(i%2 ==0 && j%2==0){
                    System.out.print(1);
                }
                else{
                    System.out.print(0);
                }
            }
            System.out.println();
        }
    }
}
