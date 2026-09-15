package lab9;

import java.util.Scanner;

class Book {
    private String author_name;

    Book(String author_name) {
        this.author_name = author_name;
    }

    String getAuthor() {
        return author_name;
    }

    public void display() {
        System.out.println("Base Book Class");
        System.out.println("Author name : " + author_name);
    }
}

class Book_publication extends Book {
    private String title;

    Book_publication(String author_name, String title) {
        super(author_name);
        this.title = title;
    }

    public void display() {
        System.out.println("Book Publication Class");
        System.out.println("Author name : " + getAuthor());
        System.out.println("Book Publication title : " + title);
    }
}

class Paper_publication extends Book {
    private String title;

    Paper_publication(String author_name, String title) {
        super(author_name);
        this.title = title;
    }

    public void display() {
        System.out.println("Paper Publication Class");
        System.out.println("Author name : " + getAuthor());
        System.out.println("Paper Publication title : " + title);
    }
}

public class Program4 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Book b;

        System.out.println("Enter Author's name : ");
        String au = sc.nextLine();
        sc.nextLine();
        System.out.println("Enter subclass : ");
        String sub = sc.nextLine();
        sc.nextLine();

        if (sub.equalsIgnoreCase("Book")) {
            System.out.println("Enter book publication title : ");
            String bpt = sc.nextLine();
            b = new Book_publication(au, bpt);
        }
        else {
            System.out.println("Enter paper publication title : ");
            String ppt = sc.nextLine();
            b = new Book_publication(au, ppt);
        }

        b.display();

        sc.close();
    }
}
