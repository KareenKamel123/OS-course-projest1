package project1;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
public class ChildProcess {
    public static void main(String[] args) {
        if (args.length < 5) {
            System.out.println("0 0 0");
            return;
        }

        String folderPath = args[0];
        int startIndex = Integer.parseInt(args[1]);
        int endIndex = Integer.parseInt(args[2]);
        int filterColumn = Integer.parseInt(args[3]);
        String filterValue = args[4];

        runChild(folderPath, startIndex, endIndex, filterColumn, filterValue);
    }
    private static void runChild(String folderPath, int startIndex, int endIndex, int filterColumn, String filterValue) {
        File folder = new File(folderPath);
        File[] files = folder.listFiles();
        if (files == null || files.length == 0) {
            System.out.println("0 0 0");
            return;
        }

        long totalOrders = 0;
        double totalRevenue = 0;
        double totalProfit = 0;
        for (int i = startIndex; i < endIndex; i++) {
            if (i < 0 || i >= files.length) {
                continue;
            }

            File csvFile = files[i];
            if (csvFile == null || !csvFile.getName().endsWith(".csv")) {
                continue;
            }
            try (BufferedReader reader = new BufferedReader(new FileReader(csvFile))) {
                String line = reader.readLine(); 
                if (line == null) {
                    continue;
                }

                while ((line = reader.readLine()) != null) {
                    String[] cols = line.split(",");
                    String columnValue = cols[filterColumn].trim();
                    if (!columnValue.equalsIgnoreCase(filterValue)) {
                        continue;
                    }

                    try {
                        double rowRevenue = Double.parseDouble(cols[11].trim());
                        double rowProfit = Double.parseDouble(cols[13].trim());

                        totalOrders++;
                        totalRevenue += rowRevenue;
                        totalProfit += rowProfit;

                    } catch (NumberFormatException e) {
                    }
                }

            } catch (IOException e) {
            }
        }
        System.out.println(totalOrders + " " + totalRevenue + " " + totalProfit);
    }
}
