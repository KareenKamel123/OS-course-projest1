package project1;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
public class MultiThreading{
    static long totalOrders = 0;
    static double totalRevenue = 0;
    static double totalProfit = 0;
    public static void approachMultiThread(int numThreads, int filterColumn, String filterValue) throws Exception {
        totalOrders = 0;
        totalRevenue = 0.0;
        totalProfit = 0.0;
        long startTime = System.currentTimeMillis();
        File[] files = loadFiles();
        if (files == null) {
            System.out.println("No CSV files");
            return;
        }
     
        Thread[] threads = new Thread[numThreads];
        ThreadWorker[] workers = new ThreadWorker[numThreads];
        //spliting the files depending on the number of threads we want
        int filesPerThread = files.length / numThreads;
        if (files.length % numThreads != 0) {
            filesPerThread = filesPerThread + 1;
        }
        //determain the stating and ending index of files for each thread
        for (int i = 0; i < numThreads; i++) {
            int startIndex = i * filesPerThread;
            int endIndex = Math.min(startIndex + filesPerThread, files.length);
            if (startIndex >= files.length) {
                threads[i] = null;
                workers[i] = null;
                continue;
            }
            ThreadWorker w = new ThreadWorker(files, startIndex, endIndex, filterColumn, filterValue);
            workers[i] = w;
            Thread t = new Thread(w);
            threads[i] = t;
            t.start();
        }
        for (int i = 0; i < numThreads; i++) {
            if (threads[i] != null) {
                threads[i].join();
            }
        }
        for (int i = 0; i < numThreads; i++) {
            if (workers[i] != null) {
                totalOrders += workers[i].orders;
                totalRevenue += workers[i].revenue;
                totalProfit += workers[i].profit;
            }
        }

        long endTime = System.currentTimeMillis();
        printResults(startTime, endTime, numThreads);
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

    public static void printResults(long startTime, long endTime, int numThread) {
        System.out.println("Multithreading Results (threads = " + numThread + "):");
        System.out.println("Total number of orders: " + totalOrders);
        System.out.println("Total revenue: " + totalRevenue);
        System.out.println("Total profit: " + totalProfit);
        System.out.println("Execution time: " + (endTime - startTime) + " ms");
    }
}
