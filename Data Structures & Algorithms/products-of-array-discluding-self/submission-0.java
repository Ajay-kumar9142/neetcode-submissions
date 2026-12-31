class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] pre = new int[nums.length];
        int[] suf = new int[nums.length];

        pre[0] = 1;
        suf[nums.length-1] = 1;

        for(int i=0; i<nums.length-1; i++){
            pre[i+1] = pre[i]*nums[i];
            suf[nums.length-2-i] = suf[nums.length-1-i]*nums[nums.length-1-i];
        }
        
        int[] ans = new int[nums.length];
        for(int i=0; i<nums.length; i++){
            ans[i] = pre[i]*suf[i];
        }

        return ans;
    }
}  
