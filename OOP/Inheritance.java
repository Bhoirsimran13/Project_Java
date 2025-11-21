
class Book {
    String title;
    String author;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    public void displayBookInfo() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
    }
}

class FictionBook extends Book {
    String genre;

    public FictionBook(String title, String author, String genre) {
        super(title, author);
        this.genre = genre;
    }

    public void displayFictionInfo() {
        displayBookInfo();
        System.out.println("Genre: " + genre);
    }
}

class Novel extends FictionBook {
    int pageCount;

    public Novel(String title, String author, String genre, int pageCount) {
        super(title, author, genre);
        this.pageCount = pageCount;
    }

    public void displayNovelInfo() {
        displayFictionInfo();
        System.out.println("Page Count: " + pageCount);
    }
}

public class Inheritance {
    public static void main(String[] args) {
        
        Novel n = new Novel("The Hobbit", "J.R.R. Tolien", "Fantasy", 310);
        n.displayNovelInfo();
        
    }
}
