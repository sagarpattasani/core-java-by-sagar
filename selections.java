public class selections {
    public static void main(String[] args) {
        

    int arr[]={1,5,4,3,2};
    int k=arr.length;

    int temp;
    int minidx;

    for (int ar:arr) {
        System.out.println(ar +"");
        
    }
    for (int i=0;i<k;i++) {
        minidx=i;
        for(int j=i+1; j<k;j++){

        if (arr[minidx]>arr[j]) {
            minidx=j;     
        }}
        temp=arr[minidx];
        arr[minidx]=arr[i];    
        arr[i]=temp;
}
    
for (int a:arr) {
    System.out.print(a + "");
}
    }
    }
    

