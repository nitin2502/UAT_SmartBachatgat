package util;

import java.io.*;

public class RowTracker {

    private static final String FILE_PATH =
            "src/test/resources/EXCEL/RowTracker.txt";

    public static int getLastUsedRow() {
        try {
            File file = new File(FILE_PATH);

            if (!file.exists()) {
                return 0;   // start from row 0
            }

            BufferedReader br = new BufferedReader(new FileReader(file));
            String line = br.readLine();
            br.close();

            if (line == null || line.isEmpty()) {
                return 0;
            }

            return Integer.parseInt(line.trim());
        } catch (Exception e) {
            return 0;
        }
    }

    public static void updateLastUsedRow(int row) {
        try {
            FileWriter fw = new FileWriter(FILE_PATH, false);
            fw.write(String.valueOf(row));
            fw.close();
        } catch (Exception ignored) { }
    }
}
