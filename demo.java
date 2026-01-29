
class L{
    int x;
     L(){
        System.out.println("con");
        
    }
     L(int y){
        x=y;
        System.out.println(y);
        System.out.println(x);
        y=x;
        System.out.println(x);
        System.out.println(y);
        
        System.out.println("hdhfhcon");
        
    }
    
    {
        System.out.println("sagar");
        
    }
   
    {
        System.out.println("sagar");
    }
    static {
         

        System.out.println("static");
    }

}

public class demo {
    static {

        System.out.println("static");
    }
    
    


        public static void main(String[] args) {
        System.out.println("hello");
        L d=new L();
        L k=new L(1);
    
    
        
        }
    static {
      System.out.println("static");
    }
    
    
        
    
}
