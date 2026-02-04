public class insertion {
    public static void main(String[] args) {
        int arr []= {2,6,5,4,3,0};
        int k = arr.length;
        for (int i=1; i<k;i++) {
           int max =arr[i];
         int  j=i-1;

         while (j>=0 &&  arr[j]>max) {
            arr[j+1]=arr[j]; 
               j--;
         }
         arr[j+1]=max;
            }
            for (int a:arr) {
                System.out.println(a);
                
            }


            
        }

        
    }
    
