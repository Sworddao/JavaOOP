package JavaOopQnFive;

public class Main{
    public static void main(String[] args){
        
        Mobile m1 = new Mobile("Samsung", 10000);
        Mobile m2 = new Mobile("Asus", 40000);
        Mobile m3 = new Mobile("Apple", 175000);
        
        m1.isAffordable();
        m2.isAffordable();
        m3.isAffordable();
    }
}