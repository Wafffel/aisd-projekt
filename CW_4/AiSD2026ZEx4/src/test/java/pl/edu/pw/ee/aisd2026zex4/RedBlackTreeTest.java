package pl.edu.pw.ee.aisd2026zex4;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.ThrowableAssert.catchThrowable;
import org.junit.jupiter.api.Test;

public class RedBlackTreeTest {

    @Test
    public void should_ReturnNull_When_TreeIsEmpty() {
        RedBlackTree<Integer, String> tree = new RedBlackTree<>();

        assertThat(tree.get(1)).isNull();
    }

    @Test
    public void should_ReturnNull_When_KeyDoesNotExist() {
        RedBlackTree<Integer, String> tree = new RedBlackTree<>();
        tree.put(10, "root");

        assertThat(tree.get(5)).isNull();
    }

    @Test
    public void should_StoreAndReadValue() {
        RedBlackTree<Integer, String> tree = new RedBlackTree<>();
        tree.put(10, "value");

        assertThat(tree.get(10)).isEqualTo("value");
    }

    @Test
    public void should_UpdateValue_When_KeyAlreadyExists() {
        RedBlackTree<Integer, String> tree = new RedBlackTree<>();
        tree.put(10, "old");
        tree.put(10, "new");

        assertThat(tree.get(10)).isEqualTo("new");
    }

    @Test
    public void should_ThrowException_When_PuttingNullKey() {
        RedBlackTree<Integer, String> tree = new RedBlackTree<>();

        Throwable thrown = catchThrowable(() -> tree.put(null, "value"));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Input params (key, value) cannot be null.");
    }

    @Test
    public void should_ThrowException_When_PuttingNullValue() {
        RedBlackTree<Integer, String> tree = new RedBlackTree<>();

        Throwable thrown = catchThrowable(() -> tree.put(1, null));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Input params (key, value) cannot be null.");
    }

    @Test
    public void should_ThrowException_When_GettingNullKey() {
        RedBlackTree<Integer, String> tree = new RedBlackTree<>();

        Throwable thrown = catchThrowable(() -> tree.get(null));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Key cannot be null.");
    }

}
