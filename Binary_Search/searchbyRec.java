package Binary_Search;

public class searchbyRec {
    private int binarySearch(int[] nums, int low, int high, int target) {
        // Base case: search space is empty
        if (low > high) {
            return -1;
        }

        // Prevent integer overflow
        int mid = (high+low)/ 2;

        if (nums[mid] == target) {
            return mid;
        } else if (target > nums[mid]) {
            return binarySearch(nums, mid + 1, high, target);
        }
        return binarySearch(nums, low, mid - 1, target);
    }

    public int search(int[] nums, int target) {
        return binarySearch(nums, 0, nums.length - 1, target);
    }
}

