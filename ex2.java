abstract class  A{
    public abstract void show();

}
class B extends  A{
     public void show(){
        System.out.println("hello");
     }

}
public class ex2 {
    public static void main(String[] args) {
        
    
    A a =new B();
  
  ((B)a).show();
        
    }
}
