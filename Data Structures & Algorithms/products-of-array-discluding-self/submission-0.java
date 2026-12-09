class Solution {
    public int[] productExceptSelf(int[] nums) {
        int size = nums.length;
        int[] output = new int[size];
        int running=1;
        for(int i=0;i<size;i++){
            output[i] = running;
            running *= nums[i];
        }
        running = 1;
        for (int i = size - 1; i >= 0; i--) {
            output[i] *= running;
            running *= nums[i];
        }

        return output;
    }
}  
