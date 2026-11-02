package pl.edu.pw.ee.aisd2026zex3;

public class HashQuadraticProbing<T extends Comparable<T>> extends HashOpenAddressing<T> {

    private final int a;
    private final int b;

    public HashQuadraticProbing() {
        this(2039, 82, 9117);
    }

    public HashQuadraticProbing(int size) {
        this(size, 82, 9117);
    }

    public HashQuadraticProbing(int size, int a, int b) {
        super(size);
        this.a = a;
        this.b = b;
    }

    @Override
    int hashFunc(int key, int i) {
        int m = getSize();

        if (m == 1) {
            return 0;
        }

        key = key & Integer.MAX_VALUE;

        long step = (long) a * i + (long) b * i * i;

        return (int) ((key % m + step) % m);
    }

    public int getA() {
        return a;
    }

    public int getB() {
        return b;
    }

}
