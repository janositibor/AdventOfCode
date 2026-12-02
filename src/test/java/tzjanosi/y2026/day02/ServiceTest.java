package tzjanosi.y2026.day02;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class ServiceTest {
    static Stream<Arguments> findTotalDistanceTest() {
        return Stream.of(
                Arguments.of("testInput0.txt", 16),
                Arguments.of("testInput1.txt", 11),
                Arguments.of("testInput2.txt", 30),
                Arguments.of("testInput3.txt", 35)
        );
    }

    @ParameterizedTest
    @MethodSource
    void findTotalDistanceTest(String inputFileName, int expected) {
        ReadData readData = new ReadData(inputFileName);
        Service service = new Service(readData.getOutput().get(0));
        assertEquals(expected, service.findTotalDistance());
    }

    @Test
    void ProblemDataPart1Test() {
        ReadData readData = new ReadData("input.txt");
        Service service = new Service(readData.getOutput().get(0));
        assertEquals(3457, service.findTotalDistance());
    }

}