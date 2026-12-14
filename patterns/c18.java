public class c18{
    public static void main(String[] args) {
        int n=4;
        for(int i=n;i>=1;i--){
            char ch='Z';
            ch=(char)(ch-(26-i));
            for(int j=i;j<=n;j++){
                System.out.print(ch);
                ch++;
            }
            System.out.println();
        }
    }
}

// D
// CD
// BCD
// ABCD