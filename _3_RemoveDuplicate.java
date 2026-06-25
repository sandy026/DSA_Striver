public class _3_RemoveDuplicate {

    public static int removeDuplicates(int[] nums) {
        int nextUniqueIndex=1;
        int size=nums.length;
        if(size==1){
            return size;
        }
        for(int i=1;i<nums.length;i++){
            if(nums[i]!=nums[i-1]){
                nums[nextUniqueIndex++]=nums[i];
            }
        }
        for(int i:nums){
            System.out.print(i+" ");
        }
        return nextUniqueIndex;
    }

    public static void main(String[] args){
        int[] arr={0, 0,3,3,5,5,6};
        System.out.println("\n"+removeDuplicates(arr));
    }
}
