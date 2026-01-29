class K{
    private int x;
    private String name;
    private String city;
    K(){
        System.out.println("k");

    }
    public int getX() {
        return x;
    }
    public void setX(int x) {
        this.x = x;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getCity() {
        return city;
    }
    public void setCity(String city) {
        this.city = city;
    }


}
class z{

}


public class getandset {
    public static void main(String[] args) {
        K o=new K();
        o.setCity("hello");
        o.setName("gglll");
        System.out.println(o.getName());
    }
    
}
