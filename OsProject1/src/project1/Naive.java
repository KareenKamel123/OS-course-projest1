package project1;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
public class Naive {
    static long totalOrders = 0;
    static double totalRevenue = 0;
    static double totalProfit = 0;
    static long serialTimeNaive = 0; 
    public static void approachNaive(int filterColumn, String filterValue) {
        totalOrders = 0;
        totalRevenue = 0;
        totalProfit = 0;
        serialTimeNaive = 0;
        //loading the file is serial is so we measured the time
        long startTime = System.currentTimeMillis();
        long s1 = System.currentTimeMillis();
        File[] files = loadFiles();
        long s2 = System.currentTimeMillis();
        serialTimeNaive+=(s2-s1);
        if (files == null) 
        	return;
        // we iterate the files we load 
        for (File csvFile : files) {
            try (BufferedReader reader = new BufferedReader(new FileReader(csvFile))) {
                String line = reader.readLine();
                if (line == null)// skip header
                	continue;
             while ((line = reader.readLine()) != null) { 
            	 // we spilt the data by comma because we have CVS files
                    String[] cols = line.split(",");
                    String columnValue = cols[filterColumn].trim();
                    //colomn did not matah the selected value skip
                    if (!columnValue.equalsIgnoreCase(filterValue)) {
                        continue;
                    }
                    try {
                        double revenue = Double.parseDouble(cols[11].trim());
                        double profit = Double.parseDouble(cols[13].trim());
                        totalOrders++;
                        totalRevenue += revenue;
                        totalProfit += profit;
                    } catch (Exception e) {}
                }

            } catch (IOException e) {}
        }
        //to measure the time because this part is serial
        long s3 = System.currentTimeMillis();
        printResults();
        long s4 = System.currentTimeMillis();
        serialTimeNaive += (s4 - s3);
        long endTime = System.currentTimeMillis();
        // whole exeuction time 
        long totalTime = endTime - startTime;
        System.out.println("Execution time (ms): " + totalTime);
        System.out.println("Serial Load + Print Time (ms): " + serialTimeNaive);
    }
    //this function helps to the load the files
    public static File[] loadFiles() {
        String folderPath = "C:\\Users\\HP\\eclipse-workspace\\OsProject1\\data";
        File folder = new File(folderPath);
        File[] files = folder.listFiles();
        if (files == null || files.length == 0) {
            return null;
        }
        return files ;
        }
    public static void printResults() {
        System.out.println("Naive Results:");
        System.out.println("Total orders: " + totalOrders);
        System.out.println("Total revenue: " + totalRevenue);
        System.out.println("Total profit: " + totalProfit);
    }
}