public class HashTab{
    public static void main(String args[]) {
        int arr[]={1,2,3,2,2,5,3,1,1};
        int haas[]=new int[6];
        int highfreq=0;
        int highfreelement=0;

        //1. Count frequencies
        for(int num:arr){
            haas[num]++;
        }

        //2. Find the max frequency
        for(int i:haas){
            if(i>highfreq){
               highfreq=i;
               highfreelement=haas[i];
            }
        } 
        System.out.println("Max frequency is " + highfreq + " for elements:"+highfreelement);
        for(int i=0;i<haas.length;i++){
           if(haas[i]==highfreq){
            System.out.println(i);
           }
   
        }
        
    }
}