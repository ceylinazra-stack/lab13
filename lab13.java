import java.util.ArrayList;

public class lab13
{
    private final ArrayList<Integer> values = new ArrayList<>();

    public void readData(String filename)
    {
        try
        {
            java.io.BufferedReader input =
                new java.io.BufferedReader(
                    new java.io.FileReader(filename));

            String line;

            while ((line = input.readLine()) != null)
            {
                values.add(Integer.valueOf(line.trim()));
            }

            input.close();
        }
        catch (java.io.IOException e)
        {
            System.out.println(e.toString());
        }
    }

    public long getTotalCount()
    {
        return values.stream().count();
    }

    public long getOddCount()
    {
        return values.stream().filter(v -> v % 2 != 0).count();
    }

    public long getEvenCount()
    {
        return values.stream().filter(v -> v % 2 == 0).count();
    }

    public long getDistinctGreaterThanFiveCount()
    {
        return values.stream().filter(v -> v > 5).distinct().count();
    }

    public Integer[] getResult1()
    {
        return values.stream().filter(v -> v % 2 == 0 && v > 5 && v < 50).sorted().toArray(Integer[]::new);
    }

    public Integer[] getResult2()
    {
        return values.stream().map(v -> v * v * 3).limit(50).toArray(Integer[]::new);
    }

    public Integer[] getResult3()
    {
        return values.stream().filter(v -> v % 2 != 0).map(v -> v * 2).sorted().skip(20).distinct().toArray(Integer[]::new);
    }
}