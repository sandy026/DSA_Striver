import java.util.Scanner;

public class _2_CheckSortedArray{
    public static boolean isSorted(int[] arr){
        int size=arr.length;
        boolean isSorted=true;
        if(size==1){
            return true;
        }
        for(int i=0;i<arr.length-1;i++){
            if((arr[i]>arr[i+1])){
                isSorted=false;
                break;
            }
        }
        return isSorted;
    }
    public static void main(String[] args){

        int arr[]={1,2,3,4,5,6,7};
        System.out.print(isSorted(arr));
    }
}