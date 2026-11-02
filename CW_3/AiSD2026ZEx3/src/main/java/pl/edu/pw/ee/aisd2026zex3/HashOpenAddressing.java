package pl.edu.pw.ee.aisd2026zex3;

import pl.edu.pw.ee.aisd2026zex3.services.HashTable;

public abstract class HashOpenAddressing<T extends Comparable<T>> implements HashTable<T> {

    private final T nil = null;
    private final T deleted = (T) new DeletedMarker();
    private int size;
    private int nElems;
    private T[] hashElems;
    private final double correctLoadFactor;

    HashOpenAddressing() {
        this(2039); // initial size as random prime number
    }

    HashOpenAddressing(int size) {
        validateHashInitSize(size);

        this.size = size;
        this.hashElems = createTable(this.size);
        this.correctLoadFactor = 0.75;
    }

    @Override
    public void put(T newElem) {
        validateInputElem(newElem);
        resizeIfNeeded();

        int key = newElem.hashCode();
        int i = 0;
        int hashId = hashFunc(key, i);

        while (hashElems[hashId] != nil && hashElems[hashId] != deleted) {
            if (i + 1 == size) {
                doubleResize();
                i = -1;
            }
            i = (i + 1) % size;
            hashId = hashFunc(key, i);
        }

        hashElems[hashId] = newElem;
        nElems++;
    }

    @Override
    public T get(T elem) {
        validateInputElem(elem);

        int key = elem.hashCode();
        for (int i = 0; i < size; i++) {
            int hashId = hashFunc(key, i);
            T currentElem = hashElems[hashId];

            if (currentElem == nil) {
                return null;
            }

            if (currentElem != deleted && currentElem.compareTo(elem) == 0) {
                return currentElem;
            }
        }

        return null;
    }

    @Override
    public void delete(T elem) {
        validateInputElem(elem);

        int key = elem.hashCode();
        for (int i = 0; i < size; i++) {
            int hashId = hashFunc(key, i);
            T currentElem = hashElems[hashId];

            if (currentElem == nil) {
                return;
            }

            if (currentElem != deleted && currentElem.compareTo(elem) == 0) {
                hashElems[hashId] = deleted;
                nElems--;
                return;
            }
        }
    }

    private void validateHashInitSize(int initialSize) {
        if (initialSize < 1) {
            throw new IllegalArgumentException("Initial size of hash table cannot be lower than 1!");
        }
    }

    private void validateInputElem(T newElem) {
        if (newElem == null) {
            throw new IllegalArgumentException("Input elem cannot be null!");
        }
    }

    abstract int hashFunc(int key, int i);

    int getSize() {
        return size;
    }

    private T[] createTable(int size) {
        return (T[]) new Comparable[size];
    }

    private void resizeIfNeeded() {
        double loadFactor = countLoadFactor();

        if (loadFactor >= correctLoadFactor) {
            doubleResize();
        }
    }

    private double countLoadFactor() {
        return (double) nElems / size;
    }

    private void doubleResize() {
        this.size *= 2;

        T[] oldElems = hashElems;
        hashElems = createTable(size);
        nElems = 0;

        T currentElem;
        for (int i = 0; i < oldElems.length; i++) {
            currentElem = oldElems[i];

            if (currentElem != nil && currentElem != deleted) {
                put(currentElem);
                oldElems[i] = nil;
            }
        }
    }

    private static final class DeletedMarker implements Comparable<DeletedMarker> {
        @Override
        public int compareTo(DeletedMarker other) {
            return 0;
        }
    }
}
