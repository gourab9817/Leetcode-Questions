class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int a=0;
        int b=0;
        int max=0;
        int i=0;
        while(i<nums.length){
            if(nums[i]==1){
                a++;
                max=Math.max(a,max);
            }else{
                a=0;
            }
            i++;
        }
        return max;
    }
}