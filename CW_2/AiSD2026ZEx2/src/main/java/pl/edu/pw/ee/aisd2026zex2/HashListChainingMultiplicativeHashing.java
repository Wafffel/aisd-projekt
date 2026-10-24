package pl.edu.pw.ee.aisd2026zex2;

public class HashListChainingMultiplicativeHashing<T extends Comparable<T>> extends HashListChaining<T> {

    // private static final double A = (Math.sqrt(5) - 1) / 2;
    // private static final double A = Math.sqrt(2) - 1;
    private static final double A = 0.01;

    public HashListChainingMultiplicativeHashing() {
        super();
    }

    public HashListChainingMultiplicativeHashing(int size) {
        super(size);
    }

    @Override
    int countHashId(T value) {
        double product = value.hashCode() * A;
        double fractionalPart = product - Math.floor(product);

        return (int) (size * fractionalPart);
    }
}
