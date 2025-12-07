//Create a book class, write some attributes, static variable to be created is book count
public class book {
    String book;
    String author;
    int year;
    static int book_count;   

    book(String b, String a, int y ){
    this.book = b;
    this.author = a;
    this. year = y;
    book_count++;
    }

    void info(){
        System.out.println("name: " + book );
        System.err.println("Author: "+ author);
        System.out.println("Year: " + year);
    }

    static void Count_Book(){
        System.out.println("Book Count: " + book_count);
    }

    public static void main(String[] args) {
        book book1 = new book("abc", "xyz",2025);
        book1.info();
        book book2 = new book("ghj", "yui", 2024);
        book2.info();
        Count_Book();
    }

}


