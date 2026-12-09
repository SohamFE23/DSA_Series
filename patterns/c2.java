import java.util.Scanner;

public class c2 {
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        int a=sc.nextInt();
        for(int n=a-1;n>=0;n--){
            for(int m=n;m<a;m++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
