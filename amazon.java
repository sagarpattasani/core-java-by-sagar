
import java.util.Scanner;


interface  Services{
    Boolean delivery(Double amount,String name);
   
} 
 class Bluedart implements Services{
    
    public Boolean delivery(Double amount,String name){
     System.out.println(name +"  delivery by bluedart  "+amount);
      return  true;
    }
 }
 class firstflight implements Services{
    public Boolean delivery(Double amount,String name){
     System.out.println(name +"  delivery by firstflight  "+amount);
      return  true;
    }

 }
class feDex implements Services{
    public Boolean delivery(Double amount,String name){
     System.out.println(name +"  delivery by fedext  "+amount);
      return  true;
    }
}
class amazonorder{
    private Services z;

    // public amazonorder(Services z,Double k) {
    //     z.delivery(k);
    // }

    public amazonorder(Services z){
          this.z=z;
    }
public Boolean order(Double amount,String name){
           z.delivery(amount,name);
           return  true;

}
          
}

public class amazon {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        amazonorder k=new amazonorder(new Bluedart());

        System.out.println("name of the orderer");
        String str=sc.next();
     System.out.println("enter the price ");
     Double f=sc.nextDouble();
     Boolean st=k.order(f,str);

  if (st){
    System.out.println("sucessfully order");
  }
  else{
    System.out.println("not sucessfully order");
  }
}}
