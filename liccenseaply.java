import java.util.*;
class UnderAgeException extends Exception{
    public UnderAgeException(String s){
        super( s);
        System.out.println(s);
    }
}
class OverAgeException extends Exception{
    public OverAgeException(String s){
        super(s);
        System.out.println(s);
    } 
}
class Applicant{
    int age;
    Scanner sc = new Scanner(System.in);
    public void getage(){
        System.out.println(" enter your age ");
        age =sc.nextInt();
    }
    public void verifyage() throws UnderAgeException,OverAgeException{
        if (age<=60 && age>=18){
            System.out.println(" applicable for license ");
        }
        else if (age<=18){
          UnderAgeException o=  new UnderAgeException("kiddo yor time wille be come have patients ");
          //System.out.println(o.getMessage());
           throw o;
            }
            else{
                OverAgeException o=new OverAgeException(" stay at your home take care of yourslef ");
            //   System.out.println(o.getMessage());
                throw o;
            }
        }}
      class  License{
        public void check(){
        Applicant a= new Applicant();

        try{
           a.getage();
           a.verifyage();
        }
        catch(UnderAgeException | OverAgeException e){
            System.out.println("you  aply again");
            try{
           a.getage();
           a.verifyage();
        }
        catch(UnderAgeException | OverAgeException e2){
            System.out.println("you  aply again");
            try{
           a.getage();
           a.verifyage();
        }
        catch(UnderAgeException | OverAgeException e3){
            System.out.println("you blocked ");

        }}}}}
public class liccenseaply {
    public static void main(String[] args) {
        License l=new License();
        l.check();

        
    }
    
}
