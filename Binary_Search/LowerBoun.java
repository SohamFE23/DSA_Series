package Binary_Search;

public class LowerBoun {
    public static void main(String args[]){
        int nums[]={1,2,2,3,3,4,5,6,8};
        int target=2;
        int n = nums.length;
        int low = 0;
        int high = n - 1;
        int ans = n; 

        while (low <= high) {
            int mid = (high+low)/ 2;

            if(nums[mid] >= target) { 
                ans=mid;
                high=mid-1;
            }else{
                low=mid+1;
            }
            
        }
        System.out.println(ans);
    }
}

