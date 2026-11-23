package pl.edu.pw.ee.aisd2026zex6.matrixchainorder;

import static org.assertj.core.api.Assertions.assertThat;
import org.junit.jupiter.api.Test;

public class MatrixChainOrderBottomUpTest extends MatrixChainOrderTest {

    public MatrixChainOrderBottomUpTest() {
        super(new MatrixChainOrderBottomUp());
    }

    @Test
    public void should_ReturnCorrectResult_When_BigNumsOfMatrices() {
        // given
        int nOfMatrices = 1800;
        int nOfSizes = nOfMatrices + 1;
        int sizeOfMatrix = 2;
        int[] matrixSizes = dataUtils.prepareArrayWithTheSameValue(nOfSizes, sizeOfMatrix);

        // when
        MatrixChainOrderResult result = matrixChain.findOptimalOrder(matrixSizes);
        int resultMinSum = result.getMinMultiplyCost();

        // then
        int expectedMinSum = 14392; // 2*2*2*(1800-1)=14392
        assertThat(resultMinSum).isEqualTo(expectedMinSum);
    }

    @Test
    public void should_ReconstructOptimalSolution_When_UsingClassicExample() {
        // given
        int[] matrixSizes = {30, 35, 15, 5, 10, 20, 25};

        // when
        MatrixChainOrderExtendedResult result
                = (MatrixChainOrderExtendedResult) matrixChain.findOptimalOrder(matrixSizes);
        int minMultiplyCost = result.getMinMultiplyCost();
        String optimalSolution = result.reconstructOptimalSolutions();

        System.out.println("Minimalny koszt: " + minMultiplyCost);
        System.out.println("Kolejność mnożenia: " + optimalSolution);

        // then
        assertThat(minMultiplyCost).isEqualTo(15125);
        assertThat(optimalSolution).isEqualTo("((A1(A2A3))((A4A5)A6))");
    }

}
