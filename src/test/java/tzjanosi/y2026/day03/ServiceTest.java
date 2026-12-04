package tzjanosi.y2026.day03;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class ServiceTest {
    static Stream<Arguments> countAllSquaresTest() {
        return Stream.of(
                Arguments.of("testInput1.txt", 1),
                Arguments.of("testInput11.txt", 1),
                Arguments.of("testInput12.txt", 1),
                Arguments.of("testInput13.txt", 1),
                Arguments.of("testInput14.txt", 6),
                Arguments.of("testInput15.txt", 6),
                Arguments.of("testInput16.txt", 5),
                Arguments.of("testInput17.txt", 196));
    }

    static Stream<Arguments> countSquaresTest() {
        return Stream.of(
                Arguments.of("testInput1.txt", 1),
                Arguments.of("testInput2.txt", 1),
                Arguments.of("testInput3.txt", 1),
                Arguments.of("testInput4.txt", 1),
                Arguments.of("testInput5.txt", 2),
                Arguments.of("testInput6.txt", 2),
                Arguments.of("testInput7.txt", 2),
                Arguments.of("testInput8.txt", 2),
                Arguments.of("testInput9.txt", 5),
                Arguments.of("testInput10.txt", 30)
        );
    }

    @ParameterizedTest
    @MethodSource
    void countAllSquaresTest(String inputFileName, int expected) {
        ReadData readData = new ReadData(inputFileName);
        Service service = new Service(readData.getOutput());
        assertEquals(expected, service.countAllSquares());
    }

    @ParameterizedTest
    @MethodSource
    void countSquaresTest(String inputFileName, int expected) {
        ReadData readData = new ReadData(inputFileName);
        Service service = new Service(readData.getOutput());
        assertEquals(expected, service.countSquares());
    }

    @Test
    void ProblemDataPart1Test() {
        ReadData readData = new ReadData("input.txt");
        Service service = new Service(readData.getOutput());
        assertEquals(368, service.countSquares());
    }

    @Test
    void ProblemDataPart2Test() {
        ReadData readData = new ReadData("input.txt");
        Service service = new Service(readData.getOutput());
        assertEquals(2072, service.countAllSquares());
    }
}