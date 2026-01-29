class Helo{
    int num1,num2;
    Helo(){
        super();
        System.out.println("one parameter");

    }

    public Helo(int num1, int num2) {
        this(num1);
        this.num1 = num1;
        this.num2 = num2;
        System.out.println("3 param");
    }
    

     Helo(int num1){
        this();
        
        this.num1=num1;
        System.out.println("2 para ");

        }
        void dis(){
            System.out.println(num1);
            System.out.println(num2);
        }
    }



class constructers{
public static void main(String[] args) {
    Helo s=new Helo(3,4);
    s.dis();
    

    
}
}