import java.io.*;
import java.util.TreeSet;

public class MainBookStore {
    public static void main(String[] args) {
    String home = System.getProperty("user.home");
   TreeSet<Book> bookStore = new TreeSet<>();

    String folderPath = home + File.separator + "bookStore";
   String fileName = "books.txt";

    readBooksFromFile(bookStore, folderPath, fileName);
    printBooksStore(bookStore);
   fillBooksSet(bookStore);
    printBooksStore(bookStore);
    saveBooksToFile(bookStore, folderPath, fileName);
    }

    private static void readBooksFromFile(TreeSet<Book> bookStore,
       String folderPath,
       String fileName) {
      String filePath = folderPath + File.separator + fileName;
      File fl = new File(filePath);

        if (fl.exists() == false) {
         System.out.println("file " + filePath + " not exists");
            return;
        }

        try {
         FileReader fr = new FileReader(fl);
         BufferedReader br = new BufferedReader(fr);

            while (true) {
        String fromFile = br.readLine();

      if (fromFile == null) {
                br.close();
                break;
      }

    // "War and Peace#Tolstoy#1225#25.5"
    String[] ar = fromFile.split("#");

      String title = ar[0];
     String author = ar[1];
     int pages = Integer.parseInt(ar[2]);
     double price = Double.parseDouble(ar[3]);

     Book book = new Book(title, author, pages, price);
          bookStore.add(book);
            }

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void saveBooksToFile(TreeSet<Book> bookStore,
                                        String folderPath,
                                        String fileName) {
        File folder = new File(folderPath);

        if (folder.exists() == false)
            folder.mkdirs();

        String filePath = folderPath + File.separator + fileName;

       File fl = new File(filePath);

        if (fl.exists() == false) {
            try {
                fl.createNewFile();
           } catch (IOException e) {
            System.out.println(e.getMessage());
          }
        }

        // "War and Peace#Tolstoy#1225#25.5"
   try {
      FileWriter fw = new FileWriter(fl);
     BufferedWriter bw = new BufferedWriter(fw);

    for (Book b : bookStore) {
        String toFile = b.getTitle()
           + "#" + b.getAuthor() + "#"
           + b.getPages() + "#"
           + b.getPrice();

      bw.write(toFile);
       bw.newLine();
 }

            bw.close();

    } catch (IOException e) {
        System.out.println(e.getMessage());
    }
   }

    private static void printBooksStore(TreeSet<Book> bookStore) {
      for (Book b : bookStore) {
       System.out.println(b);
        }
        System.out.println("********************************");
    }

    private static void fillBooksSet(TreeSet<Book> bookStore) {
    InputStreamReader isr = new InputStreamReader(System.in);
   BufferedReader br = new BufferedReader(isr);

        while (true) {
            try {
       System.out.print("Enter title >>>");
      String title = br.readLine();

       System.out.print("Enter author >>>");
       String author = br.readLine();

   System.out.print("Enter pages >>>");
    String answer = br.readLine();
     int pages = Integer.parseInt(answer);

    System.out.print("Enter price >>>");
       answer = br.readLine();
        double price = Double.parseDouble(answer);

    Book book = new Book(title, author, pages, price);
                bookStore.add(book);

    System.out.print("Another one? yes/no  >>>>");
                answer = br.readLine();

    if (answer.equalsIgnoreCase("no")) {
                    br.close();
                    break;
                }

} catch (IOException e) {
                System.out.println(e.getMessage());
         }
        }
    }
}