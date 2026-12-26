class Solution {
    public int eraseOverlapIntervals(int[][] intervals) {
        int arr[][] = new int[intervals.length][3];

        for(int i=0; i<intervals.length; i++){
            arr[i][0] = i;
            arr[i][1] = intervals[i][0];
            arr[i][2] = intervals[i][1];
        }

        Arrays.sort(arr, Comparator.comparingDouble(o -> o[2]));

        int minNO = 0;
        int lastEnd = arr[0][2];
        
        for(int i=1; i<arr.length; i++){
            if(arr[i][1]<lastEnd){
                minNO++;
            }else{
                lastEnd = arr[i][2];
            }
        }
        return minNO;
    }
}