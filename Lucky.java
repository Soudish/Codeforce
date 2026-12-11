import java.util.*;
public class Lucky {
    public static void main(String[] args){
        long n;
        Scanner sc=new Scanner(System.in);
        n=sc.nextLong();
        int flag=0;
        int four=0;
        int seven=0;
        while(n>0){
            if(n%10==4){
                four=1;
                n/=10;
                continue;
            }
            else if(n%10==7){
                seven=1;
                n/=10;
                continue;
            }
            else{
                flag=1;
                break;
            }
        }
        if(four==1 && seven==1 && flag==0){
            System.out.println("YES");
        }
        else{
            System.out.println("NO");
        }
        
    }    
}
