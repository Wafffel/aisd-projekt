package pl.edu.pw.ee.aisd2026zex1.sorters.quicksort.recursive;

import static java.util.Objects.isNull;
import pl.edu.pw.ee.aisd2026zex1.services.SortingCmp;

public class QuickSortRecursiveHoare<T extends Comparable<T>> implements SortingCmp<T> {

    @Override
    public void sort(T[] data) {
        validateParams(data);

        int left = 0;
        int right = data.length - 1;

        quickSort(data, left, right);
    }

    private void validateParams(T[] data) {
        if (isNull(data)) {
            throw new RuntimeException("Input args (data) cannot be null!");
        }
    }

    private void quickSort(T[] data, int left, int right) {
        while (left < right) {

            int pivotId = partition(data, left, right);

            if (pivotId - left < right - pivotId) {
                quickSort(data, left, pivotId);
                left = pivotId + 1;
            } else {
                quickSort(data, pivotId + 1, right);
                right = pivotId;
            }
        }
    }

    private int partition(T[] data, int start, int end) {
        T pivot = data[start];

        int left = start - 1;
        int right = end + 1;

        while (true) {

            while (data[++left].compareTo(pivot) < 0) {
            }

            while (data[--right].compareTo(pivot) > 0) {
            }

            if (left < right) {
                swap(data, left, right);
            } else {
                break;
            }

        }

        return right;
    }

    private void swap(T[] data, int firstId, int secondId) {
        if (firstId != secondId) {

            T firstVal = data[firstId];
            data[firstId] = data[secondId];
            data[secondId] = firstVal;
        }
    }

}
