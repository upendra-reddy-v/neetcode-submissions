class Solution {
    public int trap(int[] height) {
        int trapCount = 0;
        int totalSize = height.length;
        if(totalSize == 0) return 0;
        int[] leftMax = new int[totalSize], rightMax= new int[totalSize];
        leftMax[0] = height[0];
        rightMax[totalSize-1] = height[totalSize-1];
        for(int i =1; i < totalSize; i++){
            leftMax[i] = Math.max(leftMax[i-1],height[i]);
        }
        //System.out.println(Arrays.toString(leftMax));
        for(int i =totalSize-2; i >= 0; i--){
            rightMax[i] = Math.max(rightMax[i+1],height[i]);
        }
        //System.out.println(Arrays.toString(rightMax));
        for (int i = 0; i < totalSize; i++) {
            trapCount += Math.min(leftMax[i], rightMax[i]) - height[i];
        }
        return trapCount;
    }
}  
