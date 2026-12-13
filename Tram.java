import java.util.*;
import java.lang.Math.*;
public class Tram {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[][] arr=new int[n][2];
        for(int i=0;i<n;i++){
            arr[i][0]=sc.nextInt();
            arr[i][1]=sc.nextInt();
        }
        int cap=-1;
        int pas=0;
        for(int i=0;i<n;i++){
            pas=pas-arr[i][0]+arr[i][1];
            cap=Math.max(pas,cap);
        }
        System.out.println(cap);
    }
}
