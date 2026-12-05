package tzjanosi.y2026.day05;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ServiceTest {
    @Test
    void calculateSumOfAllResultsTest() {
        ReadData readData = new ReadData("testInput.txt");
        Service service = new Service(readData.getOutput().get(0));
        assertEquals(35332647L, service.calculateSumOfAllResults());
    }

    @Test
    void problemDataPart2Test() {
        ReadData readData = new ReadData("input.txt");
        Service service = new Service(readData.getOutput().get(0));
        assertEquals(38501760L, service.calculateSumOfAllResults());
    }

    @Test
    void calculateSumOfResultsTest() {
        ReadData readData = new ReadData("testInput.txt");
        Service service = new Service(readData.getOutput().get(0));
        assertEquals(4268, service.calculateSumOfResults());
    }

    @Test
    void problemDataTest() {
        ReadData readData = new ReadData("input.txt");
        Service service = new Service(readData.getOutput().get(0));
        assertEquals(26802, service.calculateSumOfResults());
    }

}