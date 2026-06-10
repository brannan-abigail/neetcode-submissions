/* Brute force: iterate through array and store another array with
 numbers encountered. 
 - Time complexity: O(nums^2)
 - Space complexity: O(num)
*/

class Solution {
    public boolean hasDuplicate(int[] nums) {
        boolean hasDuplicate = false;
        ArrayList<Integer> encounteredNums = new ArrayList<>();
        if (nums != null && nums.length > 0) {
            encounteredNums.add(nums[0]);
        }
        
        while (hasDuplicate == false) {
            // for each nums[i]
            //  add nums[i] to encounteredNum
            //  for each encounteredNum
            //      check if (nums[i] == encounteredNum)

            for (int i = 1; i < nums.length; i++) {
                
                for (int encounteredNum : encounteredNums) {
                    if (nums[i] == encounteredNum) {
                        hasDuplicate = true;
                    }
                }
                encounteredNums.add(nums[i]);
            }
            break;
        }
        return hasDuplicate;
    }
}