import java.util.*;
public class Bit {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        String[] s=new String[n];
        sc.nextLine();
        for(int i=0;i<n;i++){
            s[i]=sc.nextLine();
        }
        int y=0;
        for(String x:s){
            if(x.equals("X++") || x.equals("++X")){
                y++;
            }
            else if(x.equals("--X")||x.equals("X--")){
                y--;
            }
        }
        System.out.print(y);
    }
}
