class Solution {
    public int firstMissingPositive(int[] nums) {
        int max = 0, count = 0, min = Integer.MAX_VALUE;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < 0) {
                nums[i] = 0;
            } else if (nums[i] > 0) {
                count++;
                max = Math.max(max, nums[i]);
                min = Math.min(min, nums[i]);
            }
        }

        int maxValue = Math.min(max, count) + 1;

        // System.out.println(
        //     "Count: " + count + ", Max: " + max + ", Min: " + min + ", Range: " + maxValue
        // );
        if (count == 0 || min > 1) return 1;

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == 0) {
                continue;
            };

            int act = Math.abs(nums[i]);
            if (act > maxValue || act > nums.length) {
                nums[i] = 0;
                continue;
            }

            if (nums[act - 1] < 0) continue;
            if (nums[act - 1] == 0) {
                nums[act - 1] = 1;
            }
            
            nums[act - 1] = -nums[act - 1];
        }

        // for (int i = 0; i < nums.length; i++) {
        //     System.out.println("i: " + i + ", nums[i]: " + nums[i]);
        // }

        int k = 2;
        while (k < maxValue) {
            if (nums[k - 1] < 0) {
                k++;
                continue;
            } else {
                return k;
            }
        }
        
        return k;
    }
}