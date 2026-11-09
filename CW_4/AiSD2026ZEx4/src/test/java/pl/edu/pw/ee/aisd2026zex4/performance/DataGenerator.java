package pl.edu.pw.ee.aisd2026zex4.performance;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DataGenerator {

    public String[] generateRandData(int size) {
        List<String> data = createOrderedData(size);
        Collections.shuffle(data);
        return data.toArray(String[]::new);
    }

    public String[] generateAscData(int size) {
        return createOrderedData(size).toArray(String[]::new);
    }

    public String[] generateDescData(int size) {
        List<String> data = createOrderedData(size);
        Collections.reverse(data);
        return data.toArray(String[]::new);
    }

    private List<String> createOrderedData(int size) {
        int width = Integer.toString(Math.max(size - 1, 0)).length();
        List<String> data = new ArrayList<>(size);

        for (int i = 0; i < size; i++) {
            data.add(String.format("%0" + width + "d", i));
        }

        return data;
    }
}
