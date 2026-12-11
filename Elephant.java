import java.util.*;
public class Elephant {
    public static void main(String[] args){
        int n;
        Scanner sc=new Scanner(System.in);
        n=sc.nextInt();
        int res=0;
        if(n<=5){
            System.out.println("1");
        }
        else{
            
            res=n/5;
            if(n%5==0){
                System.out.println(res);
            }
            else{
                System.out.println(res+1);
            }
        }
    }
}
