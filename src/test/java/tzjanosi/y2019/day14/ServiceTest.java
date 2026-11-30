package tzjanosi.y2019.day14;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class ServiceTest {
    static Stream<Arguments> calculateCostTest() {
        return Stream.of(
                Arguments.of("testInput0.txt", 31),
                Arguments.of("testInput1.txt", 165),
                Arguments.of("testInput2.txt", 13312),
                Arguments.of("testInput3.txt", 180697),
                Arguments.of("testInput4.txt", 2210736)
        );
    }

    @ParameterizedTest
    @MethodSource()
    void calculateCostTest(String input, int expected) {
        ReadData readData = new ReadData(input);
        Service service = new Service(readData.getOutput());
        assertEquals(expected, service.calculateCost());
    }

    @Test
    void calculateCostProblemDataTest() {
        ReadData readData = new ReadData("input.txt");
        Service service = new Service(readData.getOutput());
        assertEquals(1920219, service.calculateCost());
    }

}