public class c19 {
    public static void main(String args[]){
        int n=4;
        for(int i=n-1;i>=0;i--){
            for(int j=i;j<n;j++){
                System.out.print("*");
            }
            System.out.println();
            
            for(int j=0; j<n-i-1; j++){
                System.out.print(" ");
            }
            System.out.println();
            for(int j=0; j<2*i+1; j++){
                System.out.print("*");
            }
        }
        
    }
    
}
