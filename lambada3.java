class N{
   public void show(){
System.out.println("heje");

   }
     public int sum(int x,int y){
        return x+y;
    }

}
public class lambada3 {
    public static void main(String[] args) {

        N obj =new N() {
           public void show(){
                System.out.println(" show method ");
            }
            public int sum(int x,int y){
                    return x+y+12;
            }

        };

        obj.show();
       System.out.println( obj.sum(12, 34));
    }
    
}

