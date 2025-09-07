import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.stream.Stream;
import java.util.stream.StreamSupport;

public class MyHashSet<E> implements Iterable<E> {
    private static final int DEFAULT_CAPACITY = 16;

    private Node<E>[] table;
    private int size;

    public MyHashSet() {
        table = new Node[DEFAULT_CAPACITY];
        size = 0;
    }

    public MyHashSet(E... elements) {
        this();
        for (E element : elements) {
            add(element);
        }
    }

    private static class Node<E> {
        final E key;
        final int hash;
        Node<E> next;

        Node(int hash, E key, Node<E> next) {
            this.hash = hash;
            this.key = key;
            this.next = next;
        }
    }

    public boolean add(E key) {
        int hash = hash(key);
        int index = (table.length - 1) & hash;

        Node<E> current = table[index];
        while (current != null) {
            if (current.hash == hash && key.equals(current.key)) {
                return false;
            }
            current = current.next;
        }

        table[index] = new Node<>(hash, key, table[index]);
        size++;

        if (size > table.length * 0.75) {
            resize();
        }

        return true;
    }

    public boolean remove(Object key) {
        int hash = hash(key);
        int index = (table.length - 1) & hash;

        Node<E> current = table[index];
        Node<E> prev = null;

        while (current != null) {
            if (current.hash == hash && key.equals(current.key)) {
                if (prev == null) {
                    table[index] = current.next;
                } else {
                    prev.next = current.next;
                }
                size--;
                return true;
            }
            prev = current;
            current = current.next;
        }

        return false;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void clear() {
        for (int i = 0; i < table.length; i++) {
            table[i] = null;
        }
        size = 0;
    }

    @Override
    public Iterator<E> iterator() {
        return new HashSetIterator();
    }

    private class HashSetIterator implements Iterator<E> {
        private Node<E> current;
        private Node<E> next;
        private int index;

        public HashSetIterator() {
            index = 0;
            next = findNext();
        }

        @Override
        public boolean hasNext() {
            return next != null;
        }

        @Override
        public E next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            current = next;
            next = findNext();
            return current.key;
        }

        @Override
        public void remove() {
            if (current == null) {
                throw new IllegalStateException();
            }
            MyHashSet.this.remove(current.key);
            current = null;
        }

        private Node<E> findNext() {
            if (next != null && next.next != null) {
                return next.next;
            }

            while (index < table.length) {
                if (table[index] != null) {
                    return table[index++];
                }
                index++;
            }

            return null;
        }
    }


    public Stream<E> stream() {
        return StreamSupport.stream(spliterator(), false);
    }


    private int hash(Object key) {
        if (key == null) {
            return 0;
        }
        int h = key.hashCode();
        return h ^ (h >>> 16);
    }

    private void resize() {
        Node<E>[] oldTable = table;
        table = new Node[oldTable.length * 2];
        size = 0; // Сбросим размер, так как add() будет увеличивать его заново

        for (Node<E> node : oldTable) {
            while (node != null) {
                Node<E> next = node.next;
                // Перехешируем элемент
                int newIndex = (table.length - 1) & node.hash;
                node.next = table[newIndex];
                table[newIndex] = node;
                size++; // Вручную увеличиваем размер
                node = next;
            }
        }
    }

    @Override
    public String toString() {
        if (size == 0) return "{}";

        StringBuilder sb = new StringBuilder("{");
        Iterator<E> it = iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append("}");
        return sb.toString();
    }
}