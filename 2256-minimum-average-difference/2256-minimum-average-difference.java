class Solution {
    public int minimumAverageDifference(int[] nums) {
        if(nums.length == 1) return 0;
        long[] arr = new long[nums.length];
        arr[0] = nums[0];
        for(int i = 1 ; i < nums.length ; i++){
            arr[i] =arr[i-1] + nums[i];
        }
        long min = Long.MAX_VALUE;
        int idx = 0;
        for(int i = 0 ; i < nums.length ; i++){
            long a = arr[i]/(i+1);
            long b = 0;
            if(i != nums.length - 1){
                b = (arr[nums.length - 1] - arr[i])/(nums.length - i - 1);
            }
            long diff = Math.abs(a - b);
            if(diff < min){
                min = diff;
                idx = i; 
            }
        }
        return idx;
    }
}