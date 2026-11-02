package pl.edu.pw.ee.aisd2026zex3;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.ThrowableAssert.catchThrowable;
import org.junit.jupiter.api.Test;
import pl.edu.pw.ee.aisd2026zex3.services.HashTable;
import static pl.edu.pw.ee.aisd2026zex3.utils.AdvancedGetters.getNumOfElems;

public class HashLinearProbingTest {

    @Test
    public void should_ThrowException_WhenInitialSizeIsLowerThanOne() {
        int initialSize = 0;

        Throwable exceptionCaught = catchThrowable(() -> {
            new HashLinearProbing<>(initialSize);
        });

        String message = "Initial size of hash table cannot be lower than 1!";

        assertThat(exceptionCaught)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(message);
    }

    @Test
    public void should_CorrectlyAddNewElems_WhenNotExistInHashTable() {
        HashTable<String> unusedNames = new HashLinearProbing<>();
        String newElem = "P. Czarnek";

        int nOfElemsBeforePut = getNumOfElems(unusedNames);
        unusedNames.put(newElem);
        int nOfElemsAfterPut = getNumOfElems(unusedNames);

        assertThat(nOfElemsBeforePut).isEqualTo(0);
        assertThat(nOfElemsAfterPut).isEqualTo(1);
    }

    @Test
    public void should_GetExistingElem_WhenPresentInHashTable() {
        HashTable<String> names = new HashLinearProbing<>();
        String value = "Ola";
        names.put(value);

        String found = names.get(value);

        assertThat(found).isEqualTo(value);
    }

    @Test
    public void should_ReturnNull_WhenElemDoesNotExistInHashTable() {
        HashTable<String> names = new HashLinearProbing<>();

        String found = names.get("Niko");

        assertThat(found).isNull();
    }

    @Test
    public void should_DeleteElem_AndLeaveRestOfHashTableIntact() {
        HashTable<String> names = new HashLinearProbing<>();
        String first = "Ala";
        String second = "Ola";
        names.put(first);
        names.put(second);

        names.delete(first);

        assertThat(names.get(first)).isNull();
        assertThat(names.get(second)).isEqualTo(second);
        assertThat(getNumOfElems(names)).isEqualTo(1);
    }

}
