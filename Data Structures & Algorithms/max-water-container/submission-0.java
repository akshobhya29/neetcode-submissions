class Solution {
    public int maxArea(int[] height) {
        int max=0;
        int area;
        int i=0;
        int j=height.length-1;
        while(i<j)
        {
            area=(j-i)*Math.min(height[i],height[j]);
                if(area>max)
                max=area;
            if(height[j]<height[i])
            j--;
            else
            i++;

        
        }
        return max;
    }
}
