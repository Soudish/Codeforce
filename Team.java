import java.util.*;
public class Team {
    public static void main(String[] args){
        int n;
        Scanner sc=new Scanner(System.in);
        n=sc.nextInt();
        int count=0;
        while(n>0){
            int x,y,z;
            x=sc.nextInt();
            y=sc.nextInt();
            z=sc.nextInt();
            if(x==1 && y==1 && z==0 || x==0 && y==1 && z==1|| x==1 && y==0 && z==1||x==1 && y==1 && z==1 ){
                count++;
            }
            n--;
        }
        System.out.println(count);
    }
}
