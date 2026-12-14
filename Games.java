import java.util.*;
public class Games {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[][] arr=new int[n][2];
        for(int i=0;i<n;i++){
            arr[i][0]=sc.nextInt();
            arr[i][1]=sc.nextInt();
        }
        int count=0;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(arr[i][0]==arr[j][1]){
                    count++;
                }
                if(arr[i][1]==arr[j][0]){
                    count++;
                }
                else{
                    continue;
                }
            }
            
        }
        System.out.println(count);
    }
}
