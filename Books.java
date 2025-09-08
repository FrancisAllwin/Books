import java.util.Scanner;

class Libraryitem {
    private String title;
    private String author;
    private int year;

    public Libraryitem(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getYear() { return year; }
    
    public void displayInfo() {
        System.out.println("Title: " + title + ", Author: " + author + ", Year: " + year);
    }
}

class Book extends Libraryitem {
    private String genre;
    public Book(String title, String author, int year, String genre) {
        super(title, author, year);
        this.genre = genre;
    }
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Genre: " + genre);
    }
}

class Magazine extends Libraryitem {
    private int issueNumber;
    public Magazine(String title, String author, int year, int issueNumber) {
        super(title, author, year);
        this.issueNumber = issueNumber;
    }
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Issue Number: " + issueNumber);
    }
}

class Library {
    private Libraryitem[] items;
    private int count;

    public Library(int size) {
        items = new Libraryitem[size];
        count = 0;
    }
    public void addItem(Libraryitem item) {
        if (count < items.length) {
            items[count++] = item;
            System.out.println("Item added successfully.\n");
        } else {
            System.out.println("Library Full!\n");
        }
    }

    public void showAllItems() {
        if (count == 0) {
            System.out.println("Library is empty.\n");
        } else {
            for (int i = 0; i < count; i++) {
                items[i].displayInfo();
                System.out.println("-----------------");
            }
        }
    }
}

public class Books {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Library library = new Library(10); // Library capacity
        int choice;

        do {
            System.out.println("==== Library Menu ====");
            System.out.println("1. Add Book");
            System.out.println("2. Add Magazine");
            System.out.println("3. Show All");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = scanner.nextInt();
            scanner.nextLine(); // Consume new line

            switch (choice) {
                case 1:
                    System.out.print("Enter title: ");
                    String bTitle = scanner.nextLine();
                    System.out.print("Enter author: ");
                    String bAuthor = scanner.nextLine();
                    System.out.print("Enter year: ");
                    int bYear = scanner.nextInt();
                    scanner.nextLine();
                    System.out.print("Enter genre: ");
                    String genre = scanner.nextLine();

                    Book book = new Book(bTitle, bAuthor, bYear, genre);
                    library.addItem(book);
                    break;

                case 2:
                    System.out.print("Enter title: ");
                    String mTitle = scanner.nextLine();
                    System.out.print("Enter author: ");
                    String mAuthor = scanner.nextLine();
                    System.out.print("Enter year: ");
                    int mYear = scanner.nextInt();
                    System.out.print("Enter issue number: ");
                    int issueNumber = scanner.nextInt();
                    scanner.nextLine();

                    Magazine magazine = new Magazine(mTitle, mAuthor, mYear, issueNumber);
                    library.addItem(magazine);
                    break;

                case 3:
                    library.showAllItems();
                    break;

                case 4:
                    System.out.println("Exiting program. Goodbye!");
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.\n");
            }

        } while (choice != 4);
        scanner.close();
    }
}
