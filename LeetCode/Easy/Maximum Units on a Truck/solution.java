class Solution {
    public int maximumUnits(int[][] boxTypes, int truckSize) {
        int arr[][] = new int[boxTypes.length][2];

        for(int i=0; i<boxTypes.length; i++){
            arr[i][0] = i;
            arr[i][1] = boxTypes[i][1];
        }

        Arrays.sort(arr, Comparator.comparing(o -> o[1], Comparator.reverseOrder()));
        int boxUnit = truckSize;
        int totalUnit = 0;

        for(int i=0; i<arr.length; i++){
            int idx = arr[i][0];
            if(boxUnit >= boxTypes[idx][0]){
                totalUnit += boxTypes[idx][0] * boxTypes[idx][1];
                boxUnit -= boxTypes[idx][0];
            }else{
                totalUnit += boxTypes[idx][1]*boxUnit;
                boxUnit = 0;
                break;
            }
        }
        return totalUnit;
    }
}