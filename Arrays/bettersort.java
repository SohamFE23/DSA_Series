package Arrays;

public class bettersort {
    class Solution {
        int nums[]={0,1,2,1,0,0,2};
        int cn0=0;
        int cn1=0;
        int cn2=0;

        for(int i=0;i<nums.length;i++){
            if(nums[i]==0) cn0++;
            else if(nums[i]==1) cn1++;
            else cn2++;
        }

        for(int i=0;i<cn0;i++) nums[i]=0;
        for(int i=cn0;i<cn0+cn1;i++) nums[i]=1;
        for(int i=cn0+cn1;i<nums.length;i++) nums[i]=2;

    }
}
}
