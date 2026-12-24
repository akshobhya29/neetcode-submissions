
        class Solution {
    public int[] productExceptSelf(int[] nums) {
        int s=1;
        int p=1;
        int[] pre=new int[nums.length];
        int[] suf=new int[nums.length];
        int[] ans=new int[nums.length];
        for(int i=0;i<nums.length-1;i++)
        {
          p=p*nums[i];
          pre[i+1]=p;
        }
        for(int j=nums.length-1;j>=1;j--)
        {
          s=s*nums[j];
          suf[j-1]=s;
        }
        ans[0]=suf[0];
        ans[nums.length-1]=pre[nums.length-1];
        for(int k=1;k<nums.length-1;k++)
        {
            ans[k]=pre[k]*suf[k];
        }
 
        return ans;
    }
}
