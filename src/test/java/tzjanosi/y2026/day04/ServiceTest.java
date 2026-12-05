package tzjanosi.y2026.day04;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ServiceTest {
    @Test
    void problemDataPart2Test() {
        ReadData readData = new ReadData("input.txt");
        Service service = new Service(readData.getOutput());
        assertEquals(1846, service.minNumberOfInstructionsForGiantBarcode());
    }

    @Test
    void minNumberOfInstructionsForGiantBarcodeTest() {
        ReadData readData = new ReadData("testInput2.txt");
        Service service = new Service(readData.getOutput());
        assertEquals(16, service.minNumberOfInstructionsForGiantBarcode());
    }

    @Test
    void minNumberOfInstructionsTest() {
        ReadData readData = new ReadData("testInput.txt");
        Service service = new Service(readData.getOutput());
        assertEquals(16, service.minNumberOfInstructions());
    }

    @Test
    void problemDataPart1Test() {
        ReadData readData = new ReadData("input.txt");
        Service service = new Service(readData.getOutput());
        assertEquals(8048, service.minNumberOfInstructions());
    }

}