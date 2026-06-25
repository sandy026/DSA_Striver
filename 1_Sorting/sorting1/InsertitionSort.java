
import java.util.*;

public class InsertitionSort {
    public static int[] insertitionSort1(int[] nums){
        for(int i=1;i<nums.length;i++){
            boolean swapped=false;
            for(int j=i;j>=1;j--){
                if(nums[j]<nums[j-1]){
                    int temp=nums[j];
                    nums[j]=nums[j-1];
                    nums[j-1]=temp;
                    swapped=true;
                }
            }
            if(!swapped){
                break;
            }
        }
        return nums;
    }
    
    public static void insertitionSort(int[] nums,int num){
        if(num==0){
            return;
        }
        int max=0;
        // boolean notSwapped=True;
        for(int i=1;i<=num;i++){
            if(nums[i]>nums[max]){
                max=i;
                // notSwapped=false;
            }
        }
        if(max!=num){
            return;
        }
        int temp=nums[num];
        nums[num]=nums[max];
        nums[max]=temp;

        insertitionSort(nums,num-1);
    }
    public static void main(String[] args){
        int[] arr={9,8,7,6,5,4,3,2,1,0};
        insertitionSort(arr,arr.length-1);
        for(int i:arr){
            System.out.print(i+" ");
        }
    }
}
