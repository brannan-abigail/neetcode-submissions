/* 
Anagram = word that has all of the letters AND rearranged 
Edge cases: null, empty
Not anagram if different length
Time complexity: O(n^3)
Space complexity: O(s)
*/
class Solution {
    public boolean isAnagram(String s, String t) {
        boolean anagramPossible;
        if (s.length() != t.length()) {
            return false;
        }
        else {
            String remainingLetters = t;

            for (char c : s.toCharArray()) {
                if (remainingLetters.contains(String.valueOf(c))) {
                    remainingLetters = remainingLetters.replaceFirst(String.valueOf(c), "");
                } else {
                    return false;
                }
            }
            anagramPossible = true;
        }
        return anagramPossible;
    }
}