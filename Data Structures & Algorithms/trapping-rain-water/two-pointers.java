class Solution {
    public int trap(int[] height) {
        int left = 0, right = height.length-1, trapCount=0;
        int leftMax=height[left], rightMax = height[right];
        while(left <= right){
            if(leftMax <= rightMax){
                trapCount += leftMax-height[left] > 0 ? leftMax-height[left] : 0;
                leftMax = Math.max(leftMax, height[left]);
                left++;
            }
            else{
                trapCount += rightMax-height[right] > 0 ? rightMax-height[right]  : 0;
                rightMax = Math.max(rightMax, height[right]);
                right--;
            }
        }
        return trapCount;
    }
}
