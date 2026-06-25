package Sorting.sorting1;

import java.util.*;
public class BubbkeSort {
    //Time Complexity:O(n^2)  average and worst O(n) best case with optimiztion 
    public static int[]  bubbleSort(int[] nums){
        for(int i=0;i<nums.length;i++){
            boolean swapped=false;
            for(int j=1;j<nums.length-i;j++){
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

    public static void bubbleSort1(int[] nums, int num){
        if(num==1){
            return;
        }
        for(int i=0;i<num-1;i++){
            if(nums[i]>nums[i+1]){
                int temp=nums[i];
                nums[i]=nums[i+1];
                nums[i+1]=temp;
            }
        }
        bubbleSort1(nums,num-1);
    }


    
    public static void main(String[] args){
        int[] nums={4,34,6,2,34,65,7,8,9,7,66,54,45,7,65,7,5,75,7};
        bubbleSort1(nums,nums.length);
        for(int i:nums){
            System.out.print(i + " ");
        }
    }
}
