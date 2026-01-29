class A{
    int x,y;
    //  A(){
    //     super();
    
    //     System.out.println("hello ");
    // }

   A(int x){
    super();
    this.x=x;
        System.out.println("hh");
    }

//      A(int x,int y){
//         this(x);
//         this.x=x;
//         this.y=y;
//         System.out.println("hep");
//     }
//     void fly(){
//         System.out.println("fly");
//     }
// }
}
class  B extends  A{
    B(int x){
        
    super(x);
    this.x=x;
    }


}



public class con2 {
    public static void main(String[] args) {
        A k = new A(12);
        B ll = new B(9);                                     
        
        
    }
    
}
