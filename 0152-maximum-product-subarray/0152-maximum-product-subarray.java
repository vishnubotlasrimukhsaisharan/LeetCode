class Solution {
    public int maxProduct(int[] nums) {
        int max1=Integer.MIN_VALUE;
        int max2=Integer.MIN_VALUE;
        int[] pre = new int[nums.length];
        int[] suf = new int[nums.length];
        pre[0] = nums[0];
        max1 = Math.max(pre[0],max1);
        for(int i=1;i<nums.length;i++){
            if(pre[i-1]==0) pre[i] = nums[i];
            else
            pre[i] = nums[i]*pre[i-1];
            max1 = Math.max(max1,pre[i]);
        }
        suf[nums.length-1] = nums[nums.length-1];
        max2 = Math.max(suf[nums.length-1],max2);
        for(int i=nums.length-2;i>=0;i--){
            if(suf[i+1]==0) suf[i] = nums[i];
            else
            suf[i] = nums[i]*suf[i+1];
            max2 = Math.max(max2,suf[i]);
        }
        return Math.max(max1,max2);
    }
}