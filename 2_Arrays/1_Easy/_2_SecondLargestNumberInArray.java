
class _2_SecondLargestNumberInArray {
    public static void main(String[] args){
        int[] nums={12,3,4,5,2,6,7,8,5,4,45,3,5434,54,3,46,554};
        System.out.println(secondLargestElement(nums));
    }
    public static int secondLargestElement(int[] nums) {
        int smallest=nums[0],largest=nums[0];
        int smallest2=Integer.MAX_VALUE,largest2=Integer.MIN_VALUE;
        for(int i=0;i<nums.length;i++){
            if(nums[i]<smallest2 && nums[i]!=smallest){
                if(smallest2>nums[i]){
                    smallest2=smallest;
                    smallest=nums[i];
                }else{
                    smallest2=nums[i];
                }
                
            }
            if(nums[i]>largest2 && nums[i]!=largest){
                if(largest<nums[i]){
                    largest2=largest;
                    largest=nums[i];
                }else{
                    largest2=nums[i];
                }
                
            }
        }
        return largest2;
    }
}