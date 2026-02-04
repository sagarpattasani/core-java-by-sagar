
class A{

public A(){
    System.out.println("a");
}
public void dis1(){
            System.out.println("display");
        }
 static   class B{
        public B(){
            System.out.println("b");
        }
        public void dis(){
            System.out.println("display");
        }

    }
}




public class lamdaexpresion {
    public static void main(String[] args) {
        A a=new A();
        a.dis1();
        System.out.println();
       A.B b=new A.B();
       b.dis();
        
    }
    
}
