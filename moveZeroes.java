class Solution {
    public void swap(int[] nums,int a,int b){
        int temp=nums[a];
        nums[a]=nums[b];
        nums[b]=temp;
        
    }
    public void moveZeroes(int[] nums) {
        int left=0;
        int right=1;
        for(int i=0; i<nums.length-1 ;i++){
            if(nums[left]==0){
                
                if(nums[right]!=0){
                    swap(nums,left,right);
                    left++;
                }
                
               right++;
            }
            else{
                left++;
                right++;
            }
                
             
                
        }

    }
}
