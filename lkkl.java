interface O{
    void hello();
    int sum(int a, int b);
    int k=10;
}
class E implements O{
   public  void hello(){
           System.out.println("hello");
    }
    public int sum(int a,int b){
           return a+b;
    }     
}





public class lkkl {

    public static void main(String[] args) {

         O a=new E();
        a.hello();
        E b =new E();
       System.out.println( b.sum(8,9));

            

    }
    
}
    

