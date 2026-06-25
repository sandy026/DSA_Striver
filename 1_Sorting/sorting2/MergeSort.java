import java.util.*;
public class MergeSort {
    public static void MergeSort(int[] nums,int low,int high){
        if(low==high){
            return;
        }
        int mid=(low+high)/2;
        MergeSort(nums,low,mid);
        MergeSort(nums,mid+1,high);

        Merge(nums,low,mid,high);
    }
    public static void Merge(int[] nums,int low,int mid,int high){
        int left=low;
        int right=mid+1;
        int k=0;
        int[] temp=new int[high-low+1];
        while(left<=mid && right<=high){
            if(nums[left]<nums[right]){
                temp[k++]=nums[left++];
            }else{
                temp[k++]=nums[right++];
            }
        }
        while(left<=mid){
            temp[k++]=nums[left++];
        }
        while(right<=high){
            temp[k++]=nums[right++];
        }

        for(int i=low;i<=high;i++){
            nums[i]=temp[i-low];
        }
    }
    public static  void main(String[] args){
        int[] arr={9,8,7,6,99,55,5,4,3,2,1};
        MergeSort(arr,0,arr.length-1);
        Arrays.stream(arr).forEach(System.out::println);
    }
    

}
