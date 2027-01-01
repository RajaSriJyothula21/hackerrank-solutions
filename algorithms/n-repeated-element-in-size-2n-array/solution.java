class Solution {
    public int repeatedNTimes(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i = 0 ; i < nums.length ; i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        System.out.println(map);
        int repeat = nums.length/2;
        for(int num : map.keySet()){
            if(map.get(num)==repeat){
                return num;
            }
        }
        return -1;
    }
}