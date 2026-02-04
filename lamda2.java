
interface  H{
    int add(int x,int y);

}


public class lamda2 {
    public static void main(String[] args) {
    
    
        H k=( x, y) -> x+y;      
        System.out.println(k.add(2,4));


        H h=(int x,int y) -> x+y; 
            
        System.out.println(h.add(2,4));
         
        };
       
        
    }
    

