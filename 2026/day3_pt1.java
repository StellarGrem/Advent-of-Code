    import java.util.*;
    import java.io.*;

    public class day3_pt1 {
        public static void main(String[] args){
            ArrayList<String[]> list = new ArrayList<>();
            long total = 0;
            try(Scanner sc = new Scanner(new File("input.txt"))){
                while(sc.hasNext()){
                    String line = sc.next();
                    // System.out.println(Arrays.toString(line.split("")));
                    // System.out.println(line);
                    list.add(line.split(""));
                }
                for(int i = 0; i < list.size(); i++){ // row
                    for(int j = 0; j < list.get(i).length; j++){ // column
                        if(list.get(i)[j].equals("#")){ // first tree
                            for(int k = j + 1; k < list.get(i).length; k++){
                                if(list.get(i)[k].equals("#")){ // second tree
                                    int length = k - j;
                                    try{
                                        if(list.get(i+length)[j].equals("#") && list.get(i+length)[k].equals("#")){
                                            total++;
                                        }
                                    } catch (IndexOutOfBoundsException e){
                                        // System.out.println(e);
                                    }
                                }
                            }
                        }
                    }
                }
                System.out.println("Total: " + total);
            }catch (Exception e){
                System.out.println(e);
            }
        }
    }
