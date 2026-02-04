


public class kjk {
    public static void main(String[] args) {
 int arr[]= {5,4,3,2,1};
 int target =2;
 int result=linearsearch(arr,target);
 System.out.println(result);
}
    
public static int linearsearch(int arr[], int target){

    for (int i = 0; i < arr.length; i++) {
        if(arr[i]==target){
        return i;
        }

    
 }
return -1;
}}
    
    

