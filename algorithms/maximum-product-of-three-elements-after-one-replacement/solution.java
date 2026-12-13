class Solution {
    public long maxProduct(int[] nums) {
        for(int i = 0; i< nums.length ; i++){
            nums[i]=Math.abs(nums[i]);
        }
        int largest = largest(nums);
        int second= getSecondLargest(nums);
        return (long)largest*second*100000;
    }
    public static int largest(int[] arr) {
        int max=arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];
            }
        }
        
        return max;    
    }
     public static int getSecondLargest(int[] arr) {
        int largest=Integer.MIN_VALUE;
        int second=Integer.MIN_VALUE;
        // code here
        for(int i=0;i<arr.length;i++){
            if(arr[i]>largest){
                second=largest;
                largest=arr[i];
            }
            else if(arr[i]>second&& arr[i]!=largest){
                second=arr[i];
            }
        }
        return second==Integer.MIN_VALUE? -1:second;
    }
}