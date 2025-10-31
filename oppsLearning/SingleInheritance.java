package oppsLearning;

class Library{
   private String libraryName;
   private int libraryCapacity;
   private String libraryLocation;

    public String getLibraryName(){
        return libraryName;
    }
    public int getLibraryCapacity(){
        return libraryCapacity;
    }
    public String getLibraryLocation(){
        return libraryLocation;
    }

   public void setValues(String libraryName,int libraryCapacity,String libraryLocation){
       this.libraryName = libraryName;
       this.libraryCapacity = libraryCapacity;
       this.libraryLocation = libraryLocation;
   }

   public void Display(){
       System.out.println("Library Name : "+getLibraryName());
       System.out.println("Library Capacity :"+getLibraryCapacity() +" "+ "Books");
       System.out.println("Library Location :"+getLibraryLocation());
   }
}
class Books extends Library{
    private String bookName;
    private String bookAuthorName;
    private int bookEdition;

    public String getBookName(){
        return bookName;
    }
    public String getBookAuthorName(){
        return bookAuthorName;
    }
    public int getBookEdition(){
        return bookEdition;
    }

    public void setBookValues(String bookName,String bookAuthorName,int bookEdition){
        this.bookName = bookName;
        this.bookAuthorName = bookAuthorName;
        this.bookEdition = bookEdition;
    }

    public void DisplayBooks(){
        System.out.println("Book Name :"+getBookName());
        System.out.println("Author Name :"+getBookAuthorName());
        System.out.println(" Book Edition :"+getBookEdition());
    }
}
public class SingleInheritance {
    public static void main(String[] args) {
        Books book = new Books();
        book.setValues("DEVA-LIBRARY",3000,"Tirutani");
        book.Display();
        System.out.println();
        book.setBookValues("The Guide","RK narayanan",2);
        book.DisplayBooks();
    }
}
