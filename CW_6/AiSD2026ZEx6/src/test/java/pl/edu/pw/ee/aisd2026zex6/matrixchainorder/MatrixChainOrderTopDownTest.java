package pl.edu.pw.ee.aisd2026zex6.matrixchainorder;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;

public class MatrixChainOrderTopDownTest extends MatrixChainOrderTest {

    public MatrixChainOrderTopDownTest() {
        super(new MatrixChainOrderTopDown());
    }

    @Test
    public void should_ReturnCorrectResult_When_UsingClassicExample() {
        int[] matrixSizes = {30, 35, 15, 5, 10, 20, 25};

        MatrixChainOrderResult result =
                new MatrixChainOrderTopDown().findOptimalOrder(matrixSizes);

        assertThat(result.getMinMultiplyCost()).isEqualTo(15125);
    }

    @Test
    public void should_ReturnCorrectResult_When_AllMatrixSizesAreEqual() {
        int numberOfMatrices = 50;
        int[] matrixSizes = new int[numberOfMatrices + 1];

        for (int i = 0; i < matrixSizes.length; i++) {
            matrixSizes[i] = 2;
        }

        MatrixChainOrderResult result =
                new MatrixChainOrderTopDown().findOptimalOrder(matrixSizes);

        assertThat(result.getMinMultiplyCost()).isEqualTo(8 * (numberOfMatrices - 1));
    }
}
