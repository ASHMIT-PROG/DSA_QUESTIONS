class Solution {
    public int numIdenticalPairs(int[] nums) {
        // 2 ptr 
        Arrays.sort(nums);
        int i = 0;
        int count = 0;
        for (int j=1;j<nums.length;j++){
            if(nums[i]==nums[j]){
                count = count+(j-i);
        
                    }
                    else{
                        i=j;
                    }
        }
        return count;
    }
}