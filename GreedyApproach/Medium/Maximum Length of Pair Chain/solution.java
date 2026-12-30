class Solution {
    public int findLongestChain(int[][] pairs) {
        Arrays.sort(pairs, Comparator.comparing(o -> o[1]));

        int chainLen = 1;
        int lastEle = pairs[0][1];
        for(int i=1; i<pairs.length; i++){
            if(pairs[i][0] > lastEle){
                chainLen++;
                lastEle = pairs[i][1];
            }
        }
        return chainLen;
    }
}