import java.util.*;
import java.io.*;

public class day2 {
    public static void main(String[] args) {
        String[] set = {"r", "o", "y", "g", "b", "v"};
        String pos = "r";
        long total = 0;
        
        try (Scanner sc = new Scanner(new File("input.txt"))) {
            while (sc.hasNext()) {
                String line = sc.next();
                System.out.println("Line: " + line);
                for(int i = 0; i < line.length(); i++){
                    String c = Character.toString(line.charAt(i));
                    // System.out.println("Current Position: " + pos + " Going to: " + c);
                    if(pos.equals(c)){
                        total += 6;
                    }else{
                        for(int j = 0; j < set.length; j++){
                            if(set[j].equals(c)){
                                total += Arrays.asList(set).indexOf(pos) > j ? 6 - Math.abs(j - Arrays.asList(set).indexOf(pos)) : Math.abs(j - Arrays.asList(set).indexOf(pos));
                            }
                        }
                    }
                    // System.out.println("Current Total: " + total);
                    pos = c;
                }
                System.out.println("Total: " + total + "\n");
                total = 0;
                pos = "r";
            }
        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
