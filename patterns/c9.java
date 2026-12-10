public class c9 {
    public static void main(String args[]){
        int a=4;
        for(int i=0; i<a; i++){
            for(int j=0; j<a-i-1; j++){
                System.out.print(" ");
            }
            for(int j=0; j<2*i+1; j++){
                System.out.print("*");
            }
            System.out.println();
        }
        for(int i=a; i>0; i--){
            for(int j=0; j<a-i; j++){
                System.out.print(" ");
            }
            for(int j=0; j<2*i-1; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
