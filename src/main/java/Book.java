public class Book implements Comparable<Book> {

    private String title;
    private String author;
    private int pages;
    private double price;

    @Override
    public String toString() {
     return "Book{" +
                "title='" + title + '\'' +
                ", author='" + author + '\'' +
                ", pages=" + pages +
                ", price=" + price +
                '}';
    }

    public Book(String title, String author, int pages, double price) {
        this.title = title;
        this.author = author;
        this.pages = pages;
        this.price = price;
    }

    public String getTitle() {
        return title;
    }

   public void setTitle(String title) {
        this.title = title;
    }

     public String getAuthor() {
        return author;
    }

  public void setAuthor(String author) {
        this.author = author;
    }

    public int getPages() {
        return pages;
    }

     public void setPages(int pages) {
        this.pages = pages;
    }

     public double getPrice() {
        return price;
    }

     public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public int compareTo(Book other) {
      int res = author.compareToIgnoreCase(other.author);

    if (res == 0)
     res = title.compareToIgnoreCase(other.title);

        return res;
    }
}