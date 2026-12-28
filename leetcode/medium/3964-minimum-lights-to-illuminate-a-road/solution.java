
class Solution {
    public int minLights(int[] lights) {

        int n = lights.length;

        // Step 1: Create difference array
        int[] diff = new int[n + 1];

        // Step 2: Mark existing bulb coverage
        for (int i = 0; i < n; i++) {

            if (lights[i] > 0) {

                int left = Math.max(0, i - lights[i]);

                int right = Math.min(n - 1, i + lights[i]);

                diff[left]++;

                diff[right + 1]--;
            }
        }

        // Step 3: Calculate prefix sum
        int coverage = 0;

        int count = 0;
        int ans = 0;

        for (int i = 0; i < n; i++) {

            coverage += diff[i];

            // Position is not illuminated
            if (coverage == 0) {
                count++;
            }

            // Position is illuminated
            else {

                ans += (count + 2) / 3;

                count = 0;
            }
        }

        // Step 4: Handle remaining dark positions
        ans += (count + 2) / 3;

        return ans;
    }
}
