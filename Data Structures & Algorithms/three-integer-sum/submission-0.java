class Solution {
    public List<List<Integer>> threeSum(int[] nums) {

        Arrays.sort(nums);
        List<List<Integer>> answer = new ArrayList<>();
        
        for (int i = 0; i < nums.length - 2; i++) {
            if (i > 0 && nums[i] == nums[i - 1]) continue;
            int target = 0 - nums[i];

            Map<Integer, Integer> map = new HashMap<>();
            for (int j = i + 1; j < nums.length; j++) {
                Integer index = map.get(target - nums[j]);
                if (index == null) map.put(nums[j], 0);
                else if (index == 0) {
                    answer.add(new ArrayList<>(
                        List.of(nums[i], nums[j], target - nums[j])
                    ));
                    map.put(target - nums[j], 1);
                } else continue;

            }
        }
        return answer;
    }
}
