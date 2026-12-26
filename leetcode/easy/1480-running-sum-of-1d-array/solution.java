class Solution {
    public int[] runningSum(int[] nums) {
        
        int sum =0;
        ArrayList<Integer>list = new ArrayList <>();
        for (int j=0;j<nums.length;j++){
            sum = sum + nums[j];
            list.add(sum);
        }
        int [] result = new int [list.size()];
        for (int k = 0;k<list.size();k++){
            result[k] = list.get(k);

        }
        return result;
        





    }
}