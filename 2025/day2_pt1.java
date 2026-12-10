import java.util.*;
import java.io.*;

class day2_pt1{
    public static void main(String[] args){
        long sum = 0;
        try (Scanner sc = new Scanner(new File("input.txt"))) {
            String[] parts = new String[0];
            while(sc.hasNext()){
                String line = sc.next();
                String[] newParts = line.split(",");
                parts = newParts.clone();
            }
            for(String range : parts){
                String[] nums = range.split("-");
                long num1 = Long.parseLong(nums[0]);
                long num2 = Long.parseLong(nums[1]);
                System.out.println("Num1: " + num1 + ", Num2: " + num2);
                for(long i = num1; i <= num2; i++){
                    String str = Long.toString(i);
                    if(str.length() % 2 != 0){ // if odd length, can't have identical halves
                        continue;
                    }
                    System.out.println("Checking length: "+ str.length());
                    System.out.printf("Comparing %s to %s\n", str.substring(0, (str.length()/2)), str.substring(str.length()/2));
                    if(str.substring(0, (str.length()/2)).equals(str.substring(str.length()/2))){
                        sum += i;
                        continue;
                    }
                }
            }
            System.out.println("Sum: " + sum);
        }
        catch(Exception e){
            System.out.println(e);
        }
    }
}
