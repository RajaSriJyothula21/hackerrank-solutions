class Solution {
    public long maxProduct(int[] arr) {
        for(int i = 0; i< arr.length ; i++){
            arr[i]=Math.abs(arr[i]);
        }
        int largest=Integer.MIN_VALUE;
        int second=Integer.MIN_VALUE;
        long ans = 0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]>largest){
                second=largest;
                largest=arr[i];
            }
            else if(arr[i]>second&& arr[i]!=largest){
                second=arr[i];
            }
        }
        ans = largest*second*100000;
        return ans;
    }
}