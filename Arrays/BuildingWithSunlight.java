public class BuildingWithSunlight {
    class Solution {
    public int visibleBuildings(int[] arr) {
        // code here
        int n = arr.length;
        int count = 0;
        int maxHeight = -1;
        
        for(int i = 0; i < n ; i++){
            if(arr[i] >= maxHeight){
                count ++;
                maxHeight = arr[i];
            }
        }
        return count;
        
        
}
