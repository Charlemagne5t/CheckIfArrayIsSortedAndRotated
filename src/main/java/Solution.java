class Solution {
    public boolean check(int[] nums) {
        boolean p = false;
        int prev = nums[0];
        for (int x : nums) {
            if (x < prev) {
                if (p) {
                    return false;
                } else if (x <= nums[0]) {
                    p = true;
                } else {
                    return false;
                }
            }
            if (p && x > nums[0]) {
                return false;
            }
            prev = x;
        }


        return true;
    }
}