class Solution {
    public int trap(int[] height) {
        int trapCount = 0;
        for (int i = 0; i < height.length; i++) {
            int leftMax = 0, rightMax = 0;
            for (int left = i - 1; left >= 0; left--) {
                if (height[left] > leftMax) {
                    leftMax = height[left];
                }
            }
            for (int right = i + 1; right < height.length; right++) {
                if (height[right] > rightMax) {
                    rightMax = height[right];
                }
            } 
            // System.out.println(height[i] +"-> ("+leftMax+" " + rightMax+")");
            if (Math.min(leftMax, rightMax) - height[i] > 0) {
                trapCount += Math.min(leftMax, rightMax) - height[i];
            }
        }
        return trapCount;
    }
}