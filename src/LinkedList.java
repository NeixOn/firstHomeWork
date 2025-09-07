import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Spliterator;
import java.util.Spliterators;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

public class LinkedList<E> implements Iterable<E> {
    private int size = 0;
    private Node<E> first;
    private Node<E> last;

    public LinkedList() {
    }

    public LinkedList(E... elements) {
        for (E element : elements) {
            add(element);
        }
    }

    private static class Node<E> {
        E item; // данные текущего узла
        Node<E> next; // ссылка на следующий элемент
        Node<E> prev; // ссылка на предыдущий элемент

        Node(Node<E> prev, E element, Node<E> next) {
            this.item = element;
            this.next = next;
            this.prev = prev;
        }
    }

    public boolean add(E e) {
        Node<E> l = last;
        Node<E> newNode = new Node<>(l, e, null);
        last = newNode;
        if (l == null)
            first = newNode;
        else
            l.next = newNode;
        size++;
        return true;
    }

    public int size() {
        return size;
    }

    public E get(int index) {
        if (index >= size()) throw new IndexOutOfBoundsException("Выход за границы массива");
        Node<E> buff = first;

        for (int i = 0; i < size(); i++) {
            if (i == index) return buff.item;
            buff = buff.next;
        }
        return last.item;
    }

    public boolean remove(int index) {
        if (index >= size()) return false;
        Node<E> buff = first;

        for (int i = 0; i < size(); i++) {
            if (i == index) {
                if (buff.prev != null) {
                    buff.prev.next = buff.next;
                } else {
                    first = buff.next;
                }
                if (buff.next != null) {
                    buff.next.prev = buff.prev;
                } else {
                    last = buff.prev;
                }
                size--;
                return true;
            }
            buff = buff.next;
        }
        return false;
    }

    public boolean addAll(Collection<? extends E> collection) {
        if (collection == null) {
            throw new NullPointerException("Collection cannot be null");
        }

        if (collection.isEmpty()) {
            return false; // Нечего добавлять
        }

        // Сохраняем текущий последний элемент
        Node<E> oldLast = last;

        // Добавляем все элементы из коллекции
        for (E element : collection) {
            add(element); // Используем существующий метод add
        }

        // Возвращаем true, так как коллекция изменилась
        return true;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void clear() {
        first = null;
        last = null;
        size = 0;
    }

    public boolean contains(Object o) {
        return stream().anyMatch(element -> Objects.equals(element, o));
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        LinkedList<?> that = (LinkedList<?>) o;
        if (size != that.size()) return false;
        Node<E> buff = first;
        for (int i = 0; i < size; i++) {
            if (!Objects.equals(buff.item, that.get(i))) return false;
            buff = buff.next;
        }
        return true;
    }

    @Override
    public int hashCode() {
        Node<E> buff = first;
        int hash = 1;
        for (int i = 0; i < size; i++) {
            hash = 31 * hash + (buff.item == null ? 0 : buff.item.hashCode());
            buff = buff.next;
        }
        return hash;
    }

    @Override
    public Iterator<E> iterator() {
        return new SimpleIterator();
    }

    // Методы для работы со Stream API

    /**
     * Возвращает последовательный Stream с элементами списка
     */
    public Stream<E> stream() {
        return StreamSupport.stream(spliterator(), false);
    }

    /**
     * Возвращает параллельный Stream с элементами списка
     */
    public Stream<E> parallelStream() {
        return StreamSupport.stream(spliterator(), true);
    }

    /**
     * Создает Spliterator для эффективной работы со Stream API
     */
    @Override
    public Spliterator<E> spliterator() {
        return Spliterators.spliterator(iterator(), size,
                Spliterator.ORDERED | Spliterator.SIZED | Spliterator.SUBSIZED);
    }

    /**
     * Выполняет действие для каждого элемента списка
     */
    @Override
    public void forEach(Consumer<? super E> action) {
        Objects.requireNonNull(action);
        Node<E> current = first;
        while (current != null) {
            action.accept(current.item);
            current = current.next;
        }
    }

    /**
     * Удаляет все элементы, удовлетворяющие условию
     */
    public boolean removeIf(Predicate<? super E> filter) {
        Objects.requireNonNull(filter);
        boolean removed = false;
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            E element = it.next();
            if (filter.test(element)) {
                it.remove();
                removed = true;
            }
        }
        return removed;
    }

    // Простой внутренний класс итератора с поддержкой remove()
    private class SimpleIterator implements Iterator<E> {
        private Node<E> current = first; // Текущий узел
        private Node<E> lastReturned = null; // Последний возвращенный узел
        private int nextIndex = 0; // Индекс следующего элемента

        @Override
        public boolean hasNext() {
            return current != null;
        }

        @Override
        public E next() {
            if (!hasNext()) {
                throw new NoSuchElementException("Нет больше элементов");
            }
            lastReturned = current;
            E item = current.item;
            current = current.next;
            nextIndex++;
            return item;
        }

        @Override
        public void remove() {
            if (lastReturned == null) {
                throw new IllegalStateException();
            }

            Node<E> lastNext = lastReturned.next;

            // Удаляем узел
            if (lastReturned.prev == null) {
                first = lastNext;
            } else {
                lastReturned.prev.next = lastNext;
            }

            if (lastNext == null) {
                last = lastReturned.prev;
            } else {
                lastNext.prev = lastReturned.prev;
            }

            if (current == lastReturned) {
                current = lastNext;
            } else {
                nextIndex--;
            }

            lastReturned = null;
            size--;
        }
    }

    @Override
    public String toString() {
        if (size == 0) return "[]";

        StringBuilder sb = new StringBuilder("[");
        Node<E> current = first;
        while (current != null) {
            sb.append(current.item);
            if (current.next != null) {
                sb.append(", ");
            }
            current = current.next;
        }
        sb.append("]");
        return sb.toString();
    }
}