package pl.edu.pw.ee.aisd2026zex6.lcs;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import org.junit.jupiter.api.Test;

public class LongestCommonSubsequenceTest {

    private final LongestCommonSubsequence lcs = new LongestCommonSubsequence();

    @Test
    public void should_ThrowException_When_LeftInputIsNull() {
        Throwable exceptionCaught = catchThrowable(() -> lcs.findLcs(null, "ABC"));

        assertThat(exceptionCaught)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Arguments cannot be null");
    }

    @Test
    public void should_ThrowException_When_TopInputIsNull() {
        Throwable exceptionCaught = catchThrowable(() -> lcs.findLcs("ABC", null));

        assertThat(exceptionCaught)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Arguments cannot be null");
    }

    @Test
    public void should_ReturnEmptyString_When_OneInputIsEmpty() {
        assertThat(lcs.findLcs("", "ABC")).isEmpty();
        assertThat(lcs.findLcs("ABC", "")).isEmpty();
    }

    @Test
    public void should_ReturnInput_When_InputsAreEqual() {
        assertThat(lcs.findLcs("ALGORITHM", "ALGORITHM")).isEqualTo("ALGORITHM");
    }

    @Test
    public void should_ReturnEmptyString_When_InputsHaveNoCommonCharacters() {
        assertThat(lcs.findLcs("ABC", "DEF")).isEmpty();
    }

    @Test
    public void should_ReturnCorrectSubsequence_When_InputsContainRepeatedCharacters() {
        assertThat(lcs.findLcs("BANANA", "ATANA")).isEqualTo("AANA");
    }

    @Test
    public void should_ReturnCorrectSubsequence_When_UsingClassicExample() {
        assertThat(lcs.findLcs("ABCBDAB", "BDCABA")).isEqualTo("BCBA");
    }
}
