
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        while (t-- > 0) {
            int a = sc.nextInt();
            int b = sc.nextInt();

            if (a == 0 && b == 0) {
                System.out.println(0);
            }
            else if (a == 0 && b == 1) {
                System.out.println(1);
            }
            else if (a == 0) {
                System.out.println(-1);
            }
            else if(a==b){
                System.out.println(a);
            }
            else {
                System.out.println(a+1);
            }
        }

        sc.close();
    }
}
