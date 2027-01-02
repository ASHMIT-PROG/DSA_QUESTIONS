class Solution {
    public int minSubArrayLen(int target, int[] nums) {
       int low  = 0;
       int high = 0;
       int sum = 0; // initially at 0
       int res = Integer.MAX_VALUE;
       int n = nums.length;
       while(high<n){

        sum = sum + nums[high];// pehle sum ko cal kiya 
            while(sum>=target){
                
                int len = high-low+1;// Iska kaam hai current sliding window mein kitne elements hain, unki length calculate karna.
                
                res = Math.min(res,len); // minimum window size lena hai

                sum = sum - nums[low]; // fire karte gaye matlab remove karte gaye jab tak min window size naa milee
                low++;



            }
            high++;
       } 
       if(res == Integer.MAX_VALUE){
        return 0;
       }
       else{
        return res;
       }
    }
}