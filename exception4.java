class Demo{
    int t;
     public  void calc() //throws ArithmeticException,ArrayIndexOutOfBoundsException
     {
        try{
          t=122/0;
            int arr[]= new int[2];
            arr[8]=12;
        }
         catch( ArithmeticException e){
            System.out.println("by demo");
             throw  e;
               
            }
            catch(ArrayIndexOutOfBoundsException e){
                System.out.println("handle by demo");
                throw  e;

            }
         
         finally{
        
            System.out.println("finished ");
         }
   }}
public class exception4 {
    public static void main(String[] args) {
      try{
       Demo d= new Demo();
        d.calc();
      } catch(ArithmeticException e){
            System.out.println(" handle by main");
        }
         catch(ArrayIndexOutOfBoundsException e){
            System.out.println(" handle by main index of bound ");
        }
    
     }
}
