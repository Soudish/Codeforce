import java.util.*;
public class Word{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        sc.nextLine();
        String[] s=new String[n];
        for(int i=0;i<n;i++){
            s[i]=sc.nextLine();
        }
        
        for(String x:s){
            int a=x.length();
            if(a>10){
                System.out.print(x.charAt(0));
                System.out.print(a-2);
                System.out.print(x.charAt(a-1)+"\n");
            }
            else{
                System.out.println(x);
            }
        }

    }
}