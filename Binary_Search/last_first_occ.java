public class last_first_occ {
    public static void main(String[] args) {
        int[] num = {2, 8, 8, 8, 8, 9, 10};
        int target = 8;

        int first = firstOcc(num, target);
        int last = lastOcc(num, target);

        System.out.println("First occurrence: " + first);
        System.out.println("Last occurrence: " + last);
    }

    private static int firstOcc(int[] nums, int target) {
        int low = 0, high = nums.length - 1;
        int first = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] == target) {
                first = mid;
                high = mid - 1;
            } else if (nums[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return first;
    }

    private static int lastOcc(int[] nums, int target) {
        int low = 0, high = nums.length - 1;
        int last = -1;
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (nums[mid] == target) {
                last = mid;
                low = mid + 1;
            } else if (nums[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return last;
    }
}
