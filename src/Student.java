import java.util.ArrayList;
import java.util.Objects;

public class Student {
    String name;
    LinkedList<Book> listOfBooks;

    public Student(String name, LinkedList<Book> listOfBooks){
        this.name = name;
        this.listOfBooks = listOfBooks;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return Objects.equals(name, student.name) && Objects.equals(listOfBooks, student.listOfBooks);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, listOfBooks);
    }

    public String getName() {
        return name;
    }

    public LinkedList<Book> getBooks(){
        return listOfBooks;
    }
    @Override
    public String toString(){
        return name;
    }
}
