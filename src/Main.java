import java.util.ArrayList;
import java.util.HashSet;

public class Main {
    public static void main(String[] args) {
        Book b1 = new Book("Война и мир", 1225, 1869);
        Book b2 = new Book("Преступление и наказание", 672, 1866);
        Book b3 = new Book("Мастер и Маргарита", 480, 1967);
        Book b4 = new Book("1984", 328, 1949);
        Book b5 = new Book("Унесенные ветром", 1037, 1936);
        Book b6 = new Book("Гарри Поттер и философский камень", 432, 1997);
        Book b7 = new Book("Властелин колец", 1200, 1954);
        Book b8 = new Book("Маленький принц", 96, 1943);
        Book b9 = new Book("Анна Каренина", 864, 1877);
        Book b10 = new Book("Три товарища", 384, 1936);
        Book b11 = new Book("Шерлок Холмс", 307, 1887);
        Book b12 = new Book("Двенадцать стульев", 416, 1928);
        Book b13 = new Book("Тихий Дон", 1500, 1940);
        Book b14 = new Book("Горе от ума", 240, 1825);
        Book b15 = new Book("Ревизор", 128, 1836);
        Book b16 = new Book("Евгений Онегин", 288, 1833);
        Book b17 = new Book("Отцы и дети", 256, 1862);

        Student student1 = new Student("Сергей", new LinkedList<Book>(b1, b2, b3, b4, b5));
        Student student2 = new Student("Анна", new LinkedList<Book>(b2, b4, b6, b8, b10));
        Student student3 = new Student("Дмитрий", new LinkedList<Book>(b1, b3, b5, b7, b9));
        Student student4 = new Student("Ольга", new LinkedList<Book>(b4, b6, b8, b13, b2));
        Student student5 = new Student("Иван", new LinkedList<Book>(b3, b5, b7, b9, b1));
        Student student6 = new Student("Артем", new LinkedList<Book>(b3, b15, b12, b17, b15));

        Student student7 = new Student("Сергей", new LinkedList<Book>(b1, b2, b3, b4, b5));
        Student student8 = new Student("Дмитрий", new LinkedList<Book>(b1, b3, b5, b7, b9));

        MyHashSet<Student> hashSetStudents = new MyHashSet<Student>(student1, student2, student3, student4, student5, student6, student7, student8);

        hashSetStudents.stream()
                .peek(System.out::println)
                .flatMap(student -> student.getBooks().stream())
                .distinct()
                .sorted((book1, book2) -> Integer.compare(book1.getPageCount(), book2.getPageCount()))
                .filter(book -> book.getYear() > 1800)
                .limit(3)
                .map(Book::getYear)
                .findFirst()
                .ifPresentOrElse(
                        year -> System.out.println("Год выпуска найденной книги: " + year),
                        () -> System.out.println("Книги, выпущенные после 2000 года, отсутствуют")
                );
    }
}