package project1;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
class ThreadWorker implements Runnable {
        File[] files;
        int startIndex;
        int endIndex;
        int filterColumn;
        String filterValue;
        long orders;
        double revenue;
        double profit;
        ThreadWorker(File[] files, int startIndex, int endIndex, int filterColumn, String filterValue) {
            this.files = files;
            this.startIndex = startIndex;
            this.endIndex = endIndex;
            this.filterColumn = filterColumn;
            this.filterValue = filterValue;
            this.orders = 0;
            this.revenue = 0;
            this.profit = 0;
        }
// here we run each thread 
        @Override
        public void run() {
        	for (int i = startIndex; i < endIndex; i++) {
                File csvFile = files[i];
                BufferedReader reader = null;

                try {
                    reader = new BufferedReader(new FileReader(csvFile));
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
                            orders++;
                            revenue+= rowRevenue;
                            profit+= rowProfit;

                        } catch (NumberFormatException e) {
                            continue;
                        }
                    }
                } catch (IOException e) {
                } finally {
                    if (reader != null) {
                        try {
                            reader.close();
                        } catch (IOException e) {
                        }
                    }}}}}