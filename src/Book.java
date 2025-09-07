import java.util.Objects;

public class Book {
    String name;
    int countPage;
    int YearOfRelease;


    public Book(String name, int countPage, int YearOfRelease){
        this.name = name;
        this.countPage = countPage;
        this.YearOfRelease = YearOfRelease;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return countPage == book.countPage && YearOfRelease == book.YearOfRelease && name.equals(book.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, countPage, YearOfRelease);
    }

    public String toString(){
        return name + ":" + countPage + ":" + YearOfRelease;
    }

    public int getPageCount(){
        return countPage;
    }

    public int getYear(){
        return YearOfRelease;
    }
}
