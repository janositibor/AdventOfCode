package tzjanosi.y2026.day01;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ServiceTest {
    @Test
    void productOfThreeMostFrequentNumbersTest() {
        ReadData readData = new ReadData("testInput.txt");
        Service service = new Service(readData.getOutput());
        assertEquals(186276L, service.productOfThreeMostFrequentNumbers());
    }

    @Test
    void problemDataTest() {
        ReadData readData = new ReadData("input.txt");
        Service service = new Service(readData.getOutput());
        assertEquals(225441216L, service.productOfThreeMostFrequentNumbers());
    }

}