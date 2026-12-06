class Solution {
    public int[] twoSum(int[] nums, int target) {
        
    Map<Integer,Integer> compmap = new HashMap<>();
    
        for (int i = 0 ;  i < nums.length ; i++) {
            int complement = target - nums[i];
            if (compmap.containsKey(complement)) {
                return new int[]{compmap.get(complement),i};
            }

            compmap.put(nums[i],i);

        }
    return new int[]{};

    }
}
