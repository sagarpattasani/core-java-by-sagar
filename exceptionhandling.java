

public class exceptionhandling {
    public static void main(String[] args) {

        try{
            System.out.println(" start ");
        int x,c,v;
         x=10/0;
         System.out.println("hello");
         v=12+12;
         System.out.println(v);
        }
        
        catch (Exception e){
            System.out.println(" give wrong ");

        }try {
            int arr[]= new int[2];
            arr[8]=12;
            int y =2/0;
        
            System.out.println("terminated");

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println(" you cross  your boundry to store ");
        }
        catch (ArithmeticException e){
            System.out.println(" any number  can not divide by the 0 ");
        }
    }
    
}
