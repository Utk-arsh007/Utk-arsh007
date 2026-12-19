class Solution {
    public int majorityElement(int[] nums) {
        int valueMax = -1;
        int max = 0;
        HashMap <Integer,Integer> map = new HashMap<>();
        for(int i = 0;i<nums.length;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        for(int value : map.keySet()){
            if(map.get(value)>max){
                max = map.get(value);
                valueMax = value;
            }
        }
        return valueMax;
    }
}