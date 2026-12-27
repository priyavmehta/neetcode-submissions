class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
        List<List<Integer>> res = new ArrayList<List<Integer>>();
        if (nums.length < 4) return res; 
        
        Arrays.sort(nums);
        int n = nums.length;
        for (int i = 0; i < n - 3; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) continue;

            for (int j = i + 1; j < n - 2; j++) {
                if (j > i + 1 && nums[j] == nums[j - 1]) continue;

                long remaining = (long)target - nums[i] - nums[j];
                int start = j + 1, end = n - 1;

                while (end > start) {
                    if (end + 1 < n && nums[end] == nums[end + 1]) {
                        end--;
                        continue;
                    }

                    if (start > j + 1 && nums[start] == nums[start - 1]) {
                        start++;
                        continue;
                    }

                    if (nums[end] + nums[start] > remaining) end--;
                    else if (nums[end] + nums[start] < remaining) start++;
                    else {
                        res.add(new ArrayList<>(
                            List.of(
                                nums[i], nums[j], nums[start], nums[end]
                            )
                        ));
                        start++;
                        end--;
                    }
                }
            }
        }

        return res;
    }
}