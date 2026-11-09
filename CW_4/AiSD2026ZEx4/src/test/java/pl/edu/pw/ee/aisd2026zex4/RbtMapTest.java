package pl.edu.pw.ee.aisd2026zex4;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.ThrowableAssert.catchThrowable;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pl.edu.pw.ee.aisd2026zex4.service.MapInterface;

public class RbtMapTest {

    private MapInterface<Integer, String> students;

    @BeforeEach
    public void setup() {
        students = new RbtMap<>();
    }

    @Test
    public void should_ThrowException_When_PuttingNullKey() {
        // given
        Integer studentId = null;
        String studentFullName = "Miś Uszatek";

        // when
        Throwable thrown = catchThrowable(() -> {
            students.setValue(studentId, studentFullName);
        });

        // then
        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Params (key, value) cannot be null.");

    }

    @Test
    public void should_ThrowException_When_PuttingNullValue() {
        Throwable thrown = catchThrowable(() -> students.setValue(1, null));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Params (key, value) cannot be null.");
    }

    @Test
    public void should_ThrowException_When_GettingByNullKey() {
        Throwable thrown = catchThrowable(() -> students.getValue(null));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("Cannot get value by null key.");
    }

    @Test
    public void should_ReturnNull_When_KeyDoesNotExist() {
        assertThat(students.getValue(1)).isNull();
    }

    @Test
    public void should_ReturnValue_When_KeyExists() {
        students.setValue(1, "Miś Uszatek");

        assertThat(students.getValue(1)).isEqualTo("Miś Uszatek");
    }

    @Test
    public void should_UpdateValue_When_KeyAlreadyExists() {
        students.setValue(1, "Miś Uszatek");
        students.setValue(1, "Bolek i Lolek");

        assertThat(students.getValue(1)).isEqualTo("Bolek i Lolek");
    }

    @Test
    public void should_FindValuesOnBothSidesOfRoot() {
        students.setValue(10, "root");
        students.setValue(5, "left");
        students.setValue(15, "right");

        assertThat(students.getValue(5)).isEqualTo("left");
        assertThat(students.getValue(10)).isEqualTo("root");
        assertThat(students.getValue(15)).isEqualTo("right");
    }

}
