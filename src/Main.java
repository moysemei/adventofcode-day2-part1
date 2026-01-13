import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        File myObj = new File("src/input.txt");
        long totalSumInvalidID = 0;

        try (Scanner myScanner = new Scanner(myObj)) {
            while (myScanner.hasNextLine()) {
                String data = myScanner.nextLine();
                String[] ranges = data.split(",");
                for (int i=0; i<ranges.length; i++) {
                    String[] bounds = ranges[i].split("-");
                    long startBoundLong = Long.parseLong(bounds[0]);
                    long endBoundLong = Long.parseLong(bounds[1]);
                    for (long j=startBoundLong; j<=endBoundLong; j++) {
                        String s = String.valueOf(j);
                        if (s.length() % 2 == 0) {
                            int mid = s.length() / 2;
                            String part1 = s.substring(0, mid);
                            String part2 = s.substring(mid);
                            if(part1.equals(part2)) {
                                totalSumInvalidID += j;
                            }
                        }
                    }
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("Error occurred.");
            e.printStackTrace();
        }
        System.out.println(totalSumInvalidID);
    }
}
