class M{
    public void fun(){
        System.out.println("fun");

    }

}
class O extends M{
    public  void fun(){
        System.out.println("gdgdg");
    }
    public void i(){
        System.out.println("l");

    }
}



public class exm {
    public static void main(String[] args) {
        
        // L l =new L();
        M k =new O();
        // B j=new B();
        k.fun();

      ((O)k).i();
    }
    
}
