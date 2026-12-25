class Solution {
    public int[] sortByBits(int[] arr) {
        int ans[] = new int[arr.length];
        
        for(int i=0; i<arr.length; i++){
            int num = arr[i];
            String binary = "";
            int count = 0;

            while(num>0){
                int rem = num%2;
                binary = rem + binary;
                num = num/2;
            }
            for(int j=0; j<binary.length(); j++){
                if(binary.charAt(j) == '1'){
                    count++;
                }
                ans[i] = count;
            }
        }
        for(int i=0; i<ans.length-1; i++){
            for(int j=i+1; j<ans.length; j++){
                if(ans[i]>ans[j] || ans[i]==ans[j] && arr[i]>arr[j]){
                    //swap ans array
                    int temp = ans[i];
                    ans[i] = ans[j];
                    ans[j] = temp;

                    //swap in original array
                    int temp2 = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp2;
                    
                }
            }
        }
        return arr;
    }
}