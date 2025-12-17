package JavaOopQnFour;

public class Laptop{

    String LaptopModel;
    int RAM;
    String Processor;

    Laptop(String LaptopModel, int RAM, String Processor){
        this.LaptopModel = LaptopModel;
        this.RAM = RAM;
        this.Processor = Processor;
    }

    void display(){
        System.out.println("Laptop Model: " + LaptopModel);
        System.out.println("RAM: " + RAM);
        System.out.println("Processor: " + Processor);
        System.out.println();
    }
}
