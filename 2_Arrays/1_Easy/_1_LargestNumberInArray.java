import java.util.*;
public class _1_LargestNumberInArray {
    
    public static void mergeSort(int[] nums,int low,int high){
        if(low==high){
            return;
        }
        int mid=low+(-low+high)/2;
        mergeSort(nums,low,mid);
        mergeSort(nums,mid+1,high);
        merge(nums,low,mid,high);
    }
    public static void merge(int []nums,int low,int mid,int high){
        int[] temp=new int[high-low+1];
        int k=0;
        int i=low,j=mid+1;
        while(i<=mid && j<=high){
            if(nums[i]<nums[j]){
                temp[k++]=nums[i++];
            }else{
                temp[k++]=nums[j++];
            }
        }
        while(i<=mid){
            temp[k++]=nums[i++];
        }
        while(j<=high){
            temp[k++]=nums[j++];
        }
        for(int ii=low;ii<=high;ii++){
            nums[ii]=temp[ii-low];
        }
    }
    public static void main(String[] args){
        int[] nums={2,3,4,5,6,56,76,34,23,3235,1};
        mergeSort(nums,0,nums.length-1);
        // for(int i:nums){
        //     System.out.print(i +" ");
        // }
        System.out.println(nums[nums.length-1]) ;
    }
}
