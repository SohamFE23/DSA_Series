public class si {
    public static void main(String[] args) {
        int arr[]={1,3,5,6,7,6};
        int l=arr.length;
        System.out.println(arr.length);
        int []nums=new int[l];

        for(int i=0;i<l;i++){
            nums[i]=arr[l-1-i];
        }
        for(int num : nums){
            System.out.print(num + " ");
        }
    }
}
