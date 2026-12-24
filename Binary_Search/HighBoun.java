package Binary_Search;

public class HighBoun {
    public static void main(String args[]){
        int nums[]={3,5,8,15,19};
        int target=9;
        int n = nums.length;
        int low = 0;
        int high = n-1;
        int ans = n; 

        while (low <= high) {
            int mid = (high+low)/ 2;

            if(nums[mid] <= target) { 
                ans=mid;
                high=mid+1;
            }else{
                low=mid+1;
            }
            
        }
        System.out.println(ans+1);
    }
}
