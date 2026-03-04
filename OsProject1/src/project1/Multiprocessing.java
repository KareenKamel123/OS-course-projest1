package project1;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class Multiprocessing {
    static long totalOrders = 0;
    static double totalRevenue = 0;
    static double totalProfit = 0;
 public static void approachMultiProcess(int numProcesses, int filterColumn, String filterValue) throws Exception {
        totalOrders = 0;
        totalRevenue = 0.0;
        totalProfit = 0.0;
        long startTime = System.currentTimeMillis();
        File[] files = loadFiles();
        if (files == null) {
            System.out.println("No CSV files");
            return;
        }

        int filesPerProcess = computeFilesPerProcess(files.length, numProcesses);
        Process[] processes = new Process[numProcesses];

        for (int i = 0; i < numProcesses; i++) {
            int startIndex = i * filesPerProcess;
            int endIndex = Math.min(startIndex + filesPerProcess, files.length);

            if (startIndex >= files.length) {
                processes[i] = null;
                continue;
            }

            processes[i] = startChildProcess(startIndex, endIndex, filterColumn, filterValue);
        }

        for (int i = 0; i < numProcesses; i++) {
            Process p = processes[i];
            if (p == null) continue;

            try (BufferedReader reader =
                         new BufferedReader(new InputStreamReader(p.getInputStream()))) {

                String line = reader.readLine();
                if (line != null && !line.isEmpty()) {
                    String[] parts = line.trim().split(" ");
                    if (parts.length == 3) {
                        totalOrders += Long.parseLong(parts[0]);
                        totalRevenue += Double.parseDouble(parts[1]);
                        totalProfit += Double.parseDouble(parts[2]);
                    }
                }

                p.waitFor();
            }
        }

        long endTime = System.currentTimeMillis();
        printResults(startTime, endTime, numProcesses);
    }

    public static int computeFilesPerProcess(int numFiles, int numProcesses) {
        int x = numFiles / numProcesses;
        if (numFiles % numProcesses != 0) x++;
        return x;
    }

    public static Process startChildProcess(int startIndex, int endIndex, int filterColumn, String filterValue) throws IOException {
      return new ProcessBuilder("java", "-cp","C:\\Users\\HP\\eclipse-workspace\\OsProject1\\bin","project1.ChildProcess",
                "C:\\Users\\HP\\eclipse-workspace\\OsProject1\\data",
                String.valueOf(startIndex),
                String.valueOf(endIndex),
                String.valueOf(filterColumn),
                filterValue).start();
    }
    public static void printResults(long startTime, long endTime, int n) {
        System.out.println("Multiprocessing Results (processes = " + n + "):");
        System.out.println("Total number of orders: " + totalOrders);
        System.out.println("Total revenue: " + totalRevenue);
        System.out.println("Total profit: " + totalProfit);
        System.out.println("Execution time: " + (endTime - startTime) + " ms");
    }
    public static File[] loadFiles() {
        String folderPath = "C:\\Users\\HP\\eclipse-workspace\\OsProject1\\data";
        File folder = new File(folderPath);
        File[] files = folder.listFiles();
        if (files == null || files.length == 0) {
            return null;
        }
        return files;
    }
}
