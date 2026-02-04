
public class strings {
    public static void main(String[] args) {
        String a="telusko";
        String b= "telusko";
       System.out.println(a==b);


        System.out.println(a.equals(b));
        String c =new String("sagar");
        String d= new String("sagar");
        System.out.println(c==d);
        System.out.println(c.equals(d));
         String e="telusko";
        String f= "telusKO";
       System.out.println(e.equalsIgnoreCase(f));


    }
}
