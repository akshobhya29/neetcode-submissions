
class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> freq=new HashMap<>();
        int i,j;
        for( i=0;i<nums.length;i++)
        {
            freq.put(nums[i],freq.getOrDefault(nums[i],0)+1);
        }
        List <Integer> x=new ArrayList<>(freq.keySet());
        x.sort((a,b)-> freq.get(b)-freq.get(a));
        int[] ans=new int[k];
        for(i=0;i<k;i++)
        {
            ans[i]=x.get(i);
        }
        return ans;
    }
}