public class c15 {
    public static void main(String[] args) {
        int n=4;
        for(int i=n;i>0;i--){
            char ch='A';
            for(int j=i;j>0;j--){
                System.out.print(ch);
                ch++;
            }
            System.out.println();
        }
    }
    
}
