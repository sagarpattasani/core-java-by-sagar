
class Hj{
        int t,r,y;
   public  void calc() throws ArithmeticException,ArrayIndexOutOfBoundsException{
try{
    t=122/0;
}
    catch (ArithmeticException e) {
            System.out.println(" wrong input ");
    }
    
    
        try {
            int arr[]= new int[2];
            arr[8]=12;
        
            System.out.println("terminated");

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println(" you cross  your boundry to store ");
        }
    

}}
         
public class exceptinhandling2 {
    public static void main(String[] args) {
        Hj l =new Hj();
        l.calc();
        
    }
    
}
