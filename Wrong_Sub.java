import java.util.*;
import java.lang.Math.*;

public class Wrong_Sub {
    public static void main(String[] args) {
        int x, y;
        Scanner sc = new Scanner(System.in);
        x = sc.nextInt();
        y = sc.nextInt();
        int r = Math.min(x, y);
        int b = Math.max(x, y);
        for (int i = r; i > 0; i--) {
            if (b % 10 == 0) {
                b /= 10;
            } else {
                b--;
            }
        }
        System.out.println(b);
    }
}
