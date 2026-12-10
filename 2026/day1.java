import java.util.*;
import java.io.*;

class Num{
    String num;
    int count;
    Num(String num, int count){
        this.num = num;
        this.count = count;
    }

    @Override
    public String toString(){
        return "Num: " + num + ", Count: " + count;
    }
}

public class day1_pt1 {
    public static void main(String[] args) {
        ArrayList<Num> set = new ArrayList<>();
        long total;
        try (Scanner sc = new Scanner(new File("input.txt"))) {
            while (sc.hasNext()) {
                boolean found = false;
                String line = sc.next();
                for(Num n : set){
                    if(n.num.equals(line)){
                        n.count++;
                        found = true;
                        break;
                    }
                }
                if(!found) set.add(new Num(line, 1));
            }
            set.sort((a, b) -> Integer.compare(b.count, a.count));
        } catch (Exception e) {
            System.out.println(e);
        }
        System.out.println(Arrays.toString(set.toArray(new Num[0])));
        total = Integer.parseInt(set.get(0).num) * Integer.parseInt(set.get(1).num) * Integer.parseInt(set.get(2).num); // part 1
        total = Integer.parseInt(set.get(set.size()-1).num) * Integer.parseInt(set.get(set.size()-2).num) * Integer.parseInt(set.get(set.size()-3).num); // part 2
        System.out.println("Total: " + total);
    }
}
