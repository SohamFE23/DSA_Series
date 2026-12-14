public class c20 {

    public static void main(String[] args) {
        int a=4;
        
        for(int i=0;i<a;i++){
            for(int j=0;j<i+1;j++){
                System.out.print("*");
            }
            for(int j=1;j<i+1;j++){
                System.out.print(" ");
            }
            System.out.println();
        }
        for(int i=a;i>0;i--){
            for(int j=i-2;j>=0;j--){
                System.out.print("*");
            }
            System.out.println();           
        }
        for(int i=0;i<a;i++){
            for(int j=a-i;j>=0;j--){
                System.out.print(" ");
            }
            for(int j=0;j<=i;j++){
                System.out.print("*");
            }
            System.out.println();
        }
        for(int i=a-1;i>0;i--){

            for(int j=a-i+1;j>=0;j--){
                System.out.print(" ");
            }
    
            for(int j=i;j>0;j--){
                System.out.print("*");
            }
            System.out.println();                   
        }
    }
}
