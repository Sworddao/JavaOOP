package JavaOopQnFour;

public class Main{
    public static void main(String[] args){

        Laptop l1 = new Laptop("Asus TUF Dash F15", 16, "Intel i7");
        Laptop l2 = new Laptop("Acer Nitro 5", 8, "AMD Ryzen 7 9800X3D");
        Laptop l3 = new Laptop("Lenovo Legion 5", 12, "Intel i5");

        if(l1.RAM > 8){
            l1.display();
        }
        if(l2.RAM > 8){
            l2.display();
        }
        if(l3.RAM > 8){
            l3.display();
        }

    }
}