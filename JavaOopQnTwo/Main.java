package JavaOopQnTwo;

public class Main{
    public static void main(String[] args){
        
        Rectangle r1 = new Rectangle();
        Rectangle r2 = new Rectangle();
        
        r1.length = 2;
        r1.breadth = 4;
        
        r2.length = 6;
        r2.breadth = 8;
        
        System.out.println("First Rectangle");
        System.out.println("Length: " + r1.length + "\nBreadth: " + r1.breadth);
        
        System.out.println("\nSecond Rectagnle");
        System.out.println("Length: " + r2.length + "\nBreadth: " + r2.breadth);
        
        System.out.println("\nArea of first rectangle: " + r1.length * r1.breadth);
        System.out.println("Area of Second rectangle: " + r2.length * r2.breadth);
    }
}