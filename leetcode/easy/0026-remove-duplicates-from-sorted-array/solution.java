class Solution {
    public int removeDuplicates(int[] nums) {
        int left = 0; // left pointer at 0 index
        if(nums.length==0){// check kiya ki array empty toh nahi
            return 0; // if empty no elements 
        }

        for (int right =1;right<=nums.length-1;right++){// right pointer initially just left ke baad
        //nums.length-1 = aakhri element tak
        if(nums[left]!=nums[right]){
            left++;
            nums[left]=nums[right];//updatation statement

        }
        
        
        }
        return left+1; // coz mann lo 3 elementsunie mile toh 0,1,2 so for 0 based indexing  we used 3
    }
}