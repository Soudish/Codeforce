import java.util.*;
import java.lang.Math.*;
public class Sum {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[][] arr=new int[n][3];
        for(int i=0;i<n;i++){
            for(int j=0;j<3;j++){
                arr[i][j]=sc.nextInt();
            }
        }
        for(int i=0;i<n;i++){
            int sum=0;
            for(int j=0;j<3;j++){
                sum+=arr[i][j];
            }
            if(sum==(2*Math.max(arr[i][0],Math.max(arr[i][1],arr[i][2])))){ 
                System.out.println("Yes");
            }
            else{
                System.out.println("No");
            }
        }
    }
}
