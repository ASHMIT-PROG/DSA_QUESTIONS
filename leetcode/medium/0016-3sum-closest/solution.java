class Solution {
    public int threeSumClosest(int[] nums, int target) {
        
        Arrays.sort(nums);// array ko sort kiya for 2 ptr
        int n = nums.length;

        int result_sum = nums[0]+nums[1]+nums[2]; // initial result sum taki baad me woh traverse ke sath update ho

        int min_diff = Integer.MAX_VALUE; // initially compare ke liye

        for (int i =0;i<n-2;i++){
            
            int left = i+1;

            int right = n-1;


            while(left<right){

                            int sum = nums[i]+nums[left]+nums[right];

                
                if(sum == target){
                    return target;
                }

                else if(sum<target){
                    left++;
                }

                else {
                    right--;
                }

                int diff_to_target = Math.abs(sum - target);

                if (diff_to_target<min_diff){
                        result_sum = sum;
                        min_diff = diff_to_target;
                }




            }   

            









        }

        return result_sum;

    }
}