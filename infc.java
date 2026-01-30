


interface O{
    void hello();
    int sum(int a, int b);
    int k=10;// final public 
}
interface  L {
    public abstract void sum();
   final public  int b=10;
}
interface k extends O{ // interface to interface only extends 
}
class E implements O{
   public  void hello(){
           System.out.println("hello");
    }
    public int sum(int a,int b){
           return a+b;
    }  }
    class P implements O{
        public  void get(){
            System.out.println("get method ");

        }
        public  void hello(){
           System.out.println(" 2 hello");
    }
    public int sum(int a,int b){
           return a+b;
    }  
    }

public class infc {
    public static void main(String[] args) {

    
  O a=new P();
  
 
        a.hello();
        E b =new E();
       System.out.println( b.sum(8,9));
    
             
    }   
}
