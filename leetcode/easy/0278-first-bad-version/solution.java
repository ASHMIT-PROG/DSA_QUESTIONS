/* The isBadVersion API is defined in the parent class VersionControl.
   It returns true if the given version is bad, otherwise false. */

public class Solution extends VersionControl {

    public int firstBadVersion(int n) {

        int left = 1; 
        // Search range ka starting point.
        // First version se searching start hogi.

        int right = n;
        // Search range ka ending point.
        // Last version tak searching kar sakte hain.

        while (left < right) {
            // Jab tak left aur right alag hain,
            // tab tak binary search continue rahegi.

            int mid = left + (right - left) / 2;
            // Left aur right ke beech ka middle version calculate kar rahe hain.
            // Overflow avoid karne ke liye ye formula use kiya hai.

            if (isBadVersion(mid)) {
                // Check kar rahe hain ki mid version bad hai ya nahi.
                // Agar true aaya, toh mid bad version hai.

                right = mid;
                // Mid khud bhi first bad version ho sakta hai.
                // Isliye right ko mid par shift karenge.
                // Search ab left se mid tak hogi.

            }
            else {
                // Agar mid bad nahi hai, toh mid ek good version hai.

                left = mid + 1;
                // Mid ko answer nahi maan sakte.
                // Isliye uske next version se searching start karenge.
                // Search range ab mid+1 se right tak hogi.
            }
        }

        return left;
        // Jab left == right ho jayega, loop terminate hoga.
        // Left hi first bad version hoga.
    }
}