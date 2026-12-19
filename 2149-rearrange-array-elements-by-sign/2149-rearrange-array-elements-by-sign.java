class Solution {
    public int[] rearrangeArray(int[] nums) {
        int x = 0,y = 0;
        int [] arr1 = new int[nums.length];
        int [] arr2 = new int[nums.length];
        for(int i = 0;i<nums.length;i++){
            if(nums[i]<0){
                arr1[x++] = nums[i];
            }
            else{
                arr2[y++] = nums[i];
            }
        }
        x = 0;y = 0;
        Boolean flag = false;
        for(int i = 0;i<nums.length;i++){
            if(flag){
                nums[i] = arr1[x++];
                flag = false;
            }
            else{
                nums[i] = arr2[y++];
                flag = true;
            }
        }
        return nums;
    }
}