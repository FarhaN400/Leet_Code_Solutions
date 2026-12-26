class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] arr = new int[101];
        List<Integer> ans = new ArrayList<>();
        for(int i = 0 ; i < bulbs.size() ; i++){
            arr[bulbs.get(i)] = (arr[bulbs.get(i)] == 0) ? 1 : 0;
        }
        for(int i = 0 ; i < arr.length ; i++){
            if(arr[i] == 1){
                ans.add(i);
            }
        }
        return ans;
    }
}