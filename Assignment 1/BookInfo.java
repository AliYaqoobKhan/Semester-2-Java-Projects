package Assignment1;
import java.io.*;
import java.util.Scanner;

public class BookInfo {
    public String title;
    public String publisher;
    public String author;
    public int pages;
    public float price;
    private static int bookCount = 0;

    public BookInfo() {
        bookCount++;
    }

    public BookInfo(String title, String author, String publisher, int pages, float price) {
        bookCount++;
        this.title = title;
        this.author = author;
        this.publisher = publisher;
        this.pages = pages;
        this.price = price;
    }

    public BookInfo(String title, String author, String publisher) {
        bookCount++;
        this.title = title;
        this.author = author;
        this.publisher = publisher;
    }

    public void displayBookInfo() {
        System.out.println("Book name: " + this.title);
        System.out.println("Author name: " + this.author);
        System.out.println("Publisher name: " + this.publisher);
        System.out.println("Number of pages: " + this.pages);
    }

    public int getNumberOfBookObjs() {
        return bookCount;
    }

    public boolean save() {
        return true;
    }
}

class EbookInfo extends BookInfo {
    String fileLocation;

    public EbookInfo() {
        super();
    }

    public EbookInfo(String title, String author, String publisher, String fileLocation, int pages, float price) {
        super(title, author, publisher, pages, price);
        this.fileLocation = fileLocation;
    }

    public EbookInfo(String title, String author, String publisher, String fileLocation) {
        super(title, author, publisher);
        this.fileLocation = fileLocation;
    }

    public void displayBook() {
        try {
            File ebookFile = new File(fileLocation + ".txt");
            Scanner fileReader = new Scanner(ebookFile);

            System.out.println(this.title.toUpperCase());

            while (fileReader.hasNextLine()) {
                String line = fileReader.nextLine();
                System.out.println(line);
            }
            fileReader.close();

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }

    public void displayBookPDF() {
        try {
            Runtime.getRuntime().exec(new String[]{
                "cmd", "/c", "start", "chrome", "\"" + fileLocation + ".pdf\""
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
