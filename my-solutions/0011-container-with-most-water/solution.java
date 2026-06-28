class Solution {
    public int maxArea(int[] height) {
        int h1=0,h2=height.length-1; 
        int area = Math.min(height[h1],height[h2])*(h2-h1);int a=0;
        while(h1<h2)
        {
           if(height[h1]<height[h2])
           {
            h1++;
            a=Math.min(height[h1],height[h2])*(h2-h1);
           }
           else
           {
            h2--;
            a=Math.min(height[h1],height[h2])*(h2-h1);
           }
           if(a>area)
           area=a;

        }
        return area;
    }
}
