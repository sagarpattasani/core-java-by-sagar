class A{
    static int count;
    {
        count++;
    }
   static void dis(){
        System.out.println(count);
    }

}
class B{

}


public class count {
    public static void main(String[] args) {
        
    
    A jn =new A();
    A k= new A();
    k.dis();

    
}}
