class Solution {
    public void sortColors(int[] nums) {

        int n = nums.length;

        int nums0 = 0;
        int nums1 = 0;
        int nums2 = 0;

        for(int i = 0;i < n;i++){
            if(nums[i] == 0){
                nums0++;
            }else if(nums[i] == 1){
                nums1++;
            }else{
                nums2++;
            }
        }

        for(int i = 0;i < nums0;i++){
            nums[i] = 0;
        }
        for(int i = nums0; i < nums0+nums1; i++){
            nums[i] = 1;
        }

        for(int i = nums0+nums1; i < n;i++){
            nums[i] = 2;
        }
    }
}