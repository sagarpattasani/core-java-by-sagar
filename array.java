class Asore{
    int id;
String name;
String village;


}


public class array {
    public static void main(String[] args) {
        int arr[] = new int[7];
        arr[0]=12;
        arr [3] =34;
        // for loop
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]); 
        }
        System.out.println();

        // for each loop
        for( int ar: arr) {
            System.out.println(ar);
        }
        System.out.println();
//inrialize with declare 
         int brr[]={1,4,5,6,};
          for (int i = 0; i < brr.length; i++) {
            System.out.println(brr[i]); 
//         }
      //  2d arry
        int krr[][] =new int[2] [2];
        krr[0][0]=1;
         krr [0][1]=-1;
         krr [1][1]=12;
         krr [1] [0]=12;
        // for loop
         for(int l = 0; l<krr.length;l++) {
            for (int j= 0; j < krr[l].length; j++) {
                System.out.println(krr [l][j] + "");
            }}
            // for Each loop
        
        for ( int jhg[]: krr) {
             for ( int el: jhg) {
        
            System.out.println(el+ "");
            
        }}
    Asore [] crr= new Asore[4];
    crr[0] = new Asore();
    crr[1]= new Asore();
    crr[0].id=12;
    crr[0].name="sagar";
    System.out.println(crr[0].name + "" +crr[0].id);
    // 2D arry with intialize
   int zrr[][]={
    {1,2},
   {3,5}};
   System.out.println(zrr[1][1]);

    
    }}}
