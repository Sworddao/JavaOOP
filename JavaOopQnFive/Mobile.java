package JavaOopQnFive;

public class Mobile{

    String mobileBrand;
    double mobilePrice;

    Mobile(String mobileBrand, double mobilePrice){
        this.mobileBrand = mobileBrand;
        this.mobilePrice = mobilePrice;
    }

    void isAffordable(){
        if(mobilePrice < 20000){
            System.out.println(mobileBrand + " is affordable");
        }else{
            System.out.println(mobileBrand + " is not affordable");
        }
    }
}