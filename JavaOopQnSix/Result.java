package JavaOopQnSix;

public class Result{
    double subject1Marks;
    double subject2Marks;
    double subject3Marks;
    
    Result(double subject1Marks, double subject2Marks, double subject3Marks){
        this.subject1Marks = subject1Marks;
        this.subject2Marks = subject2Marks;
        this.subject3Marks = subject3Marks;
    }
    
    double calculateTotal() {
        return subject1Marks + subject2Marks + subject3Marks;
    }

    double calculatePercentage() {
        return (calculateTotal() / 300.0) * 100;
    }

    void display() {
        System.out.println("Subject 1: " + subject1Marks);
        System.out.println("Subject 2: " + subject2Marks);
        System.out.println("Subject 3: " + subject3Marks);
        System.out.println("Total Marks: " + calculateTotal());
        System.out.println("Percentage: " + calculatePercentage() + "%");
        System.out.println();
    }
}