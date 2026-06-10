class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> prevMap = new HashMap<>();
        int[] output = new int[2];
        int num;
        int dif;

        for (int i = 0; i < nums.length; i++) {
            num = nums[i];
            dif = target - num;

            if (prevMap.containsKey(dif)) {
                output[0] = prevMap.get(dif);
                output[1] = i;
                return output;
            }
            prevMap.put(num, i);
        }
        return output;
    }
}
