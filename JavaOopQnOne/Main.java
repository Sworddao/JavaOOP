package JavaOopQnOne;

public class Main{
    public static void main(String[] args){

        Book b1 = new Book();
        Book b2 = new Book();

        b1.bookTitle = "Top tier providence";
        b1.author = "Let me laugh";
        b1.price = 444.44;

        b2.bookTitle = "Am actually a cultivation bigshot";
        b2.author = "Kinoshita Nakui / Doshite Hakou";
        b2.price = 777.77;
        
        System.out.println("Book Title: " + b1.bookTitle + "\nAuthor: " + b1.author + "\nPrice: " + b1.price);
        System.out.println("\nBook Title: " + b2.bookTitle + "\nAuthor: " + b2.author + "\nPrice: " + b2.price);
    }
}