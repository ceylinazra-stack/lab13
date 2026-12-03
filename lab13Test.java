import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class lab13Test
{
    lab13 lab;
    Integer[] expectedResult1;
    Integer[] expectedResult2;
    Integer[] expectedResult3;

    String inputFilename = "lab13_input_data.txt";
    String expectedResultsFilename = "lab13_expected_results.txt";

    @BeforeEach
    public void setUp() throws Exception
    {
        lab = new lab13();
        lab.readData(inputFilename);

        ArrayList<ArrayList<Integer>> testData = new ArrayList<>();

        for (int i = 0; i < 3; i++)
        {
            testData.add(new ArrayList<Integer>());
        }

        java.io.BufferedReader input =
            new java.io.BufferedReader(
                new java.io.FileReader(expectedResultsFilename));

        for (int i = 0; i < testData.size(); i++)
        {
            input.readLine();

            String line;

            while ((line = input.readLine()) != null)
            {
                if (line.trim().isEmpty())
                {
                    break;
                }

                testData.get(i).add(Integer.valueOf(line.trim()));
            }
        }

        input.close();

        expectedResult1 = new Integer[testData.get(0).size()];
        expectedResult2 = new Integer[testData.get(1).size()];
        expectedResult3 = new Integer[testData.get(2).size()];

        for (int i = 0; i < expectedResult1.length; i++)
        {
            expectedResult1[i] = testData.get(0).get(i);
        }

        for (int i = 0; i < expectedResult2.length; i++)
        {
            expectedResult2[i] = testData.get(1).get(i);
        }

        for (int i = 0; i < expectedResult3.length; i++)
        {
            expectedResult3[i] = testData.get(2).get(i);
        }
    }

    @Test
    public void testGetTotalCount()
    {
        assertEquals(1000L, lab.getTotalCount());
    }

    @Test
    public void testGetOddCount()
    {
        assertEquals(507L, lab.getOddCount());
    }

    @Test
    public void testGetEvenCount()
    {
        assertEquals(493L, lab.getEvenCount());
    }

    @Test
    public void testGetDistinctGreaterThanFiveCount()
    {
        assertEquals(94L, lab.getDistinctGreaterThanFiveCount());
    }

    @Test
    public void testGetResult1()
    {
        assertArrayEquals(expectedResult1, lab.getResult1());
    }

    @Test
    public void testGetResult2()
    {
        assertArrayEquals(expectedResult2, lab.getResult2());
    }

    @Test
    public void testGetResult3()
    {
        assertArrayEquals(expectedResult3, lab.getResult3());
    }
}