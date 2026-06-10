/* 
- Brute force: cut in half and set false if encounter different char
    Time and space: O(n)
*/
class Solution {
    public boolean isPalindrome(String s) {
        boolean output = false;
        // Make all lower-case, remove spaces, remove punctuation
        String cleanedInput = s.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();

        // Identify half
        int length = cleanedInput.length();
        if (length > 0) {
            String firstHalf;
            int splitIndex = (int) Math.ceil(length/2.);
            if (length%2 == 0) {
                firstHalf = cleanedInput.substring(0, splitIndex);
            } else {
                firstHalf = cleanedInput.substring(0, splitIndex-1);
            }
            System.out.println(firstHalf);

            String secondHalf = cleanedInput.substring(splitIndex, length);
            String secondHalfReversed = new StringBuilder(secondHalf).reverse().toString();
            System.out.println(secondHalfReversed);

            // Go through each half and set false if encounter different contents
            if (firstHalf.equals(secondHalfReversed)) {
                output = true;
            }
        } else {
            output = true;
        }
        return output;
    }
}
