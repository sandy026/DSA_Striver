public class _4_LeftRotate {
    public static void leftRotateBy1(int[] arr){
        int size=arr.length;
        if(size<=1){
            return;
        }
        int elementAt0=arr[0];
        for(int i=1;i<size;i++){
            arr[i-1]=arr[i];
        }
        arr[size-1]=elementAt0;
    }
    public static void main(String[] args){
        int[] arr={1,2,3,4,5,6,7,80};
        leftRotateBy1(arr);
        for(int i:arr){
            System.out.print(i+" ");
        }
    }
}
