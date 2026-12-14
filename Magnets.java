import java.util.*;
public class Magnets{
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        String[] s=new String[n];
        sc.nextLine();
        for(int i=0;i<n;i++){
            s[i]=sc.nextLine();
        }
        int count=1;
        String p=s[0];
        for(int i=1;i<n;i++){
            if(s[i].equals(p)){
                continue;
            }
            else{
                count++;
                p=s[i];
            }
        }
        System.out.println(count);
    }
}