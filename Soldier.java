import java.util.*;
public class Soldier {
    public static void main(String[] args){
        int k,w,n;
        Scanner sc=new Scanner(System.in);
        k=sc.nextInt();
        w=sc.nextInt();
        n=sc.nextInt();
        int cost=0;
        for(int i=1;i<=n;i++){
            cost+=k*i;
        }
        if(cost>w){
            System.out.println(cost-w);
        }
        else{
            System.out.println('0');
        }
    }
}
