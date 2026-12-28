class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n+1];
        for(int i = 0 ; i < n ; i++){
            if(lights[i] > 0){
                int l = Math.max(0 ,i - lights[i]);
                int r = Math.min(n - 1 ,i + lights[i]);
                diff[l] += 1;
                diff[r+1] -= 1;
            }
        }
        for(int i = 1 ; i < n ; i++){
            diff[i] += diff[i-1];
        }
        int count = 0;
        for(int i = 0 ; i < n ; i++){
            if(diff[i] == 0){
                count++;
                for(int j = i ; j <= Math.min(n-1 , i+2) ; j++){
                    diff[j] = 1;
                }
            }
        }
        return count;
    }
}