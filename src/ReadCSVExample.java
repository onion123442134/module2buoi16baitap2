import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ReadCSVExample {
    public static void main(String[] args) {
        String filePath = "countries.csv";
        List<Country> countries = readCSV(filePath);

        for (Country c : countries) {
            System.out.println(c);
        }
    }

    public static List<Country> readCSV(String filePath) {
        List<Country> countries = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] values = line.split(",");

                int id = Integer.parseInt(values[0]);
                String code = values[1].replaceAll("\"", "");
                String name = values[2].replaceAll("\"", "");

                countries.add(new Country(id, code, name));
            }
        } catch (IOException e) {
            System.out.println(" Lỗi đọc file: " + e.getMessage());
        }

        return countries;
    }
}
