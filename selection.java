public class selection {
    public static void main(String[] args) {
        int arr[]={4,3,21,5};
        int size=arr.length;
        int big=-1;
        int temp=0;
        System.out.println("before");
        for (int ar:arr) {
    System.out.println(ar+ ""); 
}
        for (int idx=0; idx<size-1; idx++) {
            big=idx;
            for (int id = idx+1; id <size; id++) {
            if (arr[idx]<arr[id]) big=id;


             temp=arr[big];
            arr[big]=arr[idx];
            arr[idx]=temp;
            System.out.println();

            }}
           

            System.out.println("after");
        for (int ar:arr) {
    System.out.println(ar+ "");
}
}}
