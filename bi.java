public class bi {
    public static void main(String[] args) {
        int arr[]= {1,2,3,4,5,6};
        int target =4;
        System.out.println(binarysearch(arr,target,0,arr.length-1));
}
public static int binarysearch(int arr[], int target,int left,int right){
    if (left>right) return -1;
  
    int mid =(left+right)/2;
    if (arr[mid]== target) return mid;
    else if (arr[mid]<target)  return  binarysearch(arr, target,mid+1,right);
    else  return  binarysearch(arr, target,left,mid-1);
}}
