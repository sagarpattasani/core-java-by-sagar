class D{
 public int  fibo(int x){
    if (x==0 || x==1) return 1;
    return   x*fibo(x-1);

 }

}
public class recursion {
    public static void main(String[] args) {
        

        // fibonanci
        int n=5;
        D d=new D();
        int w=d.fibo(n);
     System.out.println(w);
    }
    
}
