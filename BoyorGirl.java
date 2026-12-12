import java.util.*;
public class BoyorGirl{
    public static boolean hasDuplicates(String str) {
        Set<Character> seen = new HashSet<>();
        int count=0;
        for (char c : str.toCharArray()) {
            if (!seen.add(c)) {
                continue;
            }
            else{
                count++;
            }
        }
        if(count%2==0){
            return false;
        }
        else{
            return true;
        }
    }
    public static void main(String[] args){
        String s;
        Scanner sc=new Scanner(System.in);
        s=sc.nextLine();
        if(hasDuplicates(s)){
            System.out.println("IGNORE HIM!");
        }
        else{
            System.out.println("CHAT WITH HER!");
        }
    }
}