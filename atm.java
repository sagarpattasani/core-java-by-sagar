import java.util.*;
class  InvalidcostumerEXception extends Exception{
    public InvalidcostumerEXception( String msg){
     super(msg);
}}
class Atmmachine{
    private int acc=123;
    private int pass=23;
    public int account;
    public int password;
    public void input(){
        Scanner sc =new Scanner(System.in);
        System.out.println("entern your account number ");
        account=sc.nextInt();
        System.out.println(" enter the password ");
        password= sc.nextInt();
        
    }
    public void verify ()throws InvalidcostumerEXception {
        if (account==acc && password == pass ) {
            System.out.println(" procreed cash for withdraw");
        }
        else {
             InvalidcostumerEXception ice =new InvalidcostumerEXception(" invalid details ");
             System.out.println( ice.getMessage());  
             throw ice;
    }}}

    class Bank{
      public void initiate(){
         Atmmachine l= new Atmmachine();
         try{
         l.input();
         l.verify();
        }
     catch(InvalidcostumerEXception e){
     System.out.println("try agin ");
      try{
         l.input();
         l.verify();
        }
     catch(InvalidcostumerEXception e2){
     System.out.println("try agin ");
      try{
         l.input();
         l.verify();
        }
     catch(InvalidcostumerEXception e3){
     System.out.println("you are cross your limit yo are 24 hour blocked  ");
   }}}}}

public class atm {
    public static void main(String[] args) {
         
 Bank b =new Bank();
 b.initiate();
        
    }
    
}
