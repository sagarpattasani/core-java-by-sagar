
interface O{
    void hello();
    int sum(int a, int b);
    int k=10;// 
}
interface  f  {
    default void hgh(){// default use beacuse it is method which is intialized 

    }
}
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


public class interfacessss {
    public static void main(String[] args) {
        P p=new P();
        p.get();
        p.hello();
        O o= new P();
        o.hello();
      
   
        
    }
    
}
