package Sorting.sorting1;
import java.util.*;

public class SelectionSort{
    //Time Complexity: O(n^2)
    public static int[] SelectionSort(int[] nums){
        int min=0;
        int temp=0;
        for(int i=0;i<nums.length;i++){
            for(int j=i;j<nums.length;j++){
                if(nums[min]>nums[j]){
                    min=j;
                }
            }
            temp=nums[min];
            nums[min]=nums[i];
            nums[i]=temp;


        }
        return nums;
    }
    public static void main(String[] args){
        int[] arr={4,34,6,2,34,65,7,8,9,7,66,54,45,7,65,7,5,75,7};
        arr=SelectionSort(arr);
        for(int i:arr){
            System.out.println(i);
        }
    }
}