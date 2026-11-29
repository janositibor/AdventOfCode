package tzjanosi.y2019.day13;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ServiceTest {


    @Test
    void runProblemDataTest() {
        ReadData readData = new ReadData("input.txt");
        Service service = new Service(1, readData.getOutput().get(0));
        assertEquals(427, service.countBlocks());
    }

}