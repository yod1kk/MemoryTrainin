import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import java.util.stream.Stream;

public class MemoryTrainingTests {

    static Stream<Arguments> provideDataForTesting() {
        return Stream.of(
                // Набір 1: 11 послідовних чисел
                Arguments.of(
                        11,
                        new long[][] {
                                {1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11},
                                {1, 2, 3, 4, 5, 6, 7, 8, 9, 10},
                                {2, 3, 4, 5, 6, 7, 8, 9, 10},
                                {2, 3, 4, 5, 6, 7, 8, 9},
                                {3, 4, 5, 6, 7, 8, 9},
                                {3, 4, 5, 6, 7, 8},
                                {4, 5, 6, 7, 8},
                                {4, 5, 6, 7},
                                {5, 6, 7},
                                {5, 6},
                                {6}
                        },
                        new long[] {6, 7, 8, 9, 10, 11},
                        new long[] {1, 2, 3, 4, 5}
                ),
                // Набір 2: 11 випадкових чисел
                Arguments.of(
                        11,
                        new long[][] {
                                {15, 22, 8, 45, 99, 31, 12, 7, 50, 88, 3},
                                {15, 22, 8, 45, 31, 12, 7, 50, 88, 3},
                                {15, 22, 8, 45, 31, 12, 50, 88, 3},
                                {15, 22, 8, 31, 12, 50, 88, 3},
                                {15, 22, 31, 12, 50, 88, 3},
                                {15, 22, 31, 12, 50, 88},
                                {22, 31, 12, 50, 88},
                                {22, 12, 50, 88},
                                {12, 50, 88},
                                {12, 50},
                                {50}
                        },
                        new long[] {3, 31, 45, 50, 88, 99},
                        new long[] {7, 8, 12, 15, 22}
                ),
                // Набір 3: 11 від'ємних чисел
                Arguments.of(
                        11,
                        new long[][] {
                                {-1, -2, -3, -4, -5, -6, -7, -8, -9, -10, -11},
                                {-2, -3, -4, -5, -6, -7, -8, -9, -10, -11},
                                {-2, -3, -4, -5, -6, -7, -8, -9, -10},
                                {-3, -4, -5, -6, -7, -8, -9, -10},
                                {-3, -4, -5, -6, -7, -8, -9},
                                {-4, -5, -6, -7, -8, -9},
                                {-4, -5, -6, -7, -8},
                                {-5, -6, -7, -8},
                                {-5, -6, -7},
                                {-6, -7},
                                {-6}
                        },
                        new long[] {-6, -5, -4, -3, -2, -1},
                        new long[] {-11, -10, -9, -8, -7}
                )
        );
    }

    @ParameterizedTest
    @MethodSource("provideDataForTesting")
    public void testMemoryTraining(int n, long[][] rounds, long[] expectedVasyl, long[] expectedPetro) {
        long[][] result = Main.distribute(n, rounds);
        assertArrayEquals(expectedVasyl, result[0]);
        assertArrayEquals(expectedPetro, result[1]);
    }
}