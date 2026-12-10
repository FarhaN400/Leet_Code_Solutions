class Solution {
    public int[] arrayChange(int[] nums, int[][] op) {
        HashMap<Integer , Integer> map = new HashMap<>();
        for(int i = 0 ; i < nums.length ; i++){
            map.put(nums[i] , i);
        }
        for(int i = 0 ; i < op.length ; i++){
            int temp = map.getOrDefault(op[i][0] , -1);
            if(temp != -1){
                nums[temp] = op[i][1];
                map.remove(op[i][0]);
                map.put(op[i][1] , temp);
            }
        }
        return nums;
    }
}