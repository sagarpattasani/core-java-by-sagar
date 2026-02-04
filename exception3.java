class opa{

    int t,r,y;
   public  void calc() throws ArithmeticException,ArrayIndexOutOfBoundsException{
         
          t=122/0;
            int arr[]= new int[2];
            arr[8]=12;
    
  
               System.out.println("terminated");
         
   }}



public class exception3 {
    public static void main(String[] args) {
        try{
        opa a= new opa();
        a.calc();
        }
        catch(Exception e) {
            System.out.println(" wrong value enter");
        }
        
    }
    
}
