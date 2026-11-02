package pl.edu.pw.ee.aisd2026zex3;

public class HashDoubleHashing<T extends Comparable<T>> extends HashOpenAddressing<T> {

    public HashDoubleHashing() {
        super();
    }

    public HashDoubleHashing(int size) {
        super(size);
    }

    @Override
    int hashFunc(int key, int i) {
        int m = getSize();

        if (m == 1) {
            return 0;
        }

        key = key & Integer.MAX_VALUE;

        int firstHash = key % m;
        int secondHash = 1 + key % (m - 1);

        while (greatestCommonDivisor(secondHash, m) != 1) {
            secondHash = secondHash % (m - 1) + 1;
        }

        return (int) ((firstHash + (long) i * secondHash) % m);
    }

    private int greatestCommonDivisor(int first, int second) {
        while (second != 0) {
            int remainder = first % second;
            first = second;
            second = remainder;
        }

        return first;
    }

}
