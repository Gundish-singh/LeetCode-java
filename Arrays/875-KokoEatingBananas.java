
class Solution {
    public int minEatingSpeed(int[] piles, int h) {
      int n = piles.length;
      if(h < n){
        return -1;
      }
       int max = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            max = Math.max(max, piles[i]);
        }
        int low = 1;
        int high = max;
        int ans = max;
        while(low <= high){
            int mid = low +(high - low)/2;
              if (check(piles, mid, h)) {
                    ans = mid;
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
        } 
        return ans;   
    }
    private boolean check(int [] piles, int mid , int h){
        int n = piles.length;
        long timeTaken = 0;
        for(int j = 0; j<n; j++){
            timeTaken += piles[j]/mid;
            if(piles[j]%mid != 0){
                timeTaken +=1;
            }
            if(timeTaken > h){
                return false;
            }
        }
        return true;
    }
}

