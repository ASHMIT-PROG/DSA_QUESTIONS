import java.util.*;

class Solution {
    public int firstUniqChar(String s) {

        HashMap<Character, Integer> f = new HashMap<>();

        // Step 1: Count frequency
        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (f.containsKey(ch)) {
                f.put(ch, f.get(ch) + 1);
            } 
            else {
                f.put(ch, 1);
            }
        }

        // Step 2: Find first unique character
        for (int i = 0; i < s.length(); i++) {

            char ch = s.charAt(i);

            if (f.get(ch) == 1) {
                return i;
            }
        }

        return -1;
    }
}