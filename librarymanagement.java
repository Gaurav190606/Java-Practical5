import java.util.Scanner;

class Book{
    int id;
    String title;
    String author;
    Scanner input = new Scanner(System.in);
    public void SetDetails(){
        System.out.println("Enter Book Details:");
        System.out.println("Enter Book ID:");
        id = input.nextInt();
        System.out.println("Enter Book Title:");
        title = input.next();
        System.out.println("Enter Book Author:");
        author = input.next();
        System.out.println("Book Details Entered Successfully");
        System.out.println("---------------------------------------------------");
    }
}
class Issubook extends Book{
    String IssuDate;
    String ReturnDate;
    Issubook(String IssuDate, String ReturnDate){
        this.IssuDate = IssuDate;
        this.ReturnDate = ReturnDate;
    }
    public void showDetails(){
        System.out.println("Book Id  :"+id);
        System.out.println("Book Title  :"+title);
        System.out.println("Book Author  :"+author);
        System.out.println("Issudate  :"+IssuDate);
        System.out.println("Returndate  :"+ReturnDate);
        System.out.println("---------------------------------------------------");
    }


}

public class librarymanagement {
    public static void main(String[] args) {
        Issubook book = new Issubook("12/12/2026", "18/12/25");
        book.SetDetails();
        book.showDetails();
    }
}