public class hashinn{
    public static void main(String args[]){

        int target=10;
        int arr[]={1,2,3,4,1,6,7,1,9,10};
        int start=0;

        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                System.out.println("Target is found at index "+i);
            }        
        }

    }
}