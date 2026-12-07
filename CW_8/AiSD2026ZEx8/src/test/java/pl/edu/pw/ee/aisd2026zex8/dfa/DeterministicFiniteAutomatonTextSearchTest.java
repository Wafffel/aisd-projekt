package pl.edu.pw.ee.aisd2026zex8.dfa;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;

public class DeterministicFiniteAutomatonTextSearchTest {

    @Test
    public void should_CorrectlyReturnFirst_whenGivenSimpleData() {
        // given
        String pathToFile = "src/test/resources/data/pattern_small_eof.txt";
        String pattern = "abc";

        // when
        DeterministicFiniteAutomatonTextSearch dfa = new DeterministicFiniteAutomatonTextSearch(pattern, pathToFile);
        int result = dfa.findFirst();

        // then
        int expected = 7;
        assertThat(result).isEqualTo(expected);
    }

    @Test
    public void should_CorrectlyReturnAll_whenGivenSimpleData() {
        // given
        String pathToFile = "src/test/resources/data/pattern_small_eof.txt";
        String pattern = "d";

        // when
        DeterministicFiniteAutomatonTextSearch dfa = new DeterministicFiniteAutomatonTextSearch(pattern, pathToFile);
        int[] result = dfa.findAll();

        // then
        int[] expected = {0, 1, 2, 3, 4, 5, 6};
        assertThat(result).isEqualTo(expected);
    }

    @Test
    public void should_ReturnEmptyResult_whenPatternIsEmpty() {
        // given
        String pathToFile = "src/test/resources/data/pattern_small_eof.txt";
        String pattern = "";

        // when
        DeterministicFiniteAutomatonTextSearch dfa = new DeterministicFiniteAutomatonTextSearch(pattern, pathToFile);
        int[] result = dfa.findAll();

        // then
        assertThat(result).isEmpty();
    }
}
