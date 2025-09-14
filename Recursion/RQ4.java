import java.util.*;

public class RQ4 {
    public static int calcPower(int x, int n){
        if(n==0){
            return 1;
        }
        if(x==0){
            return 0;
        }
        int xPownm1 = calcPower(x, n-1);
        int xPown = x*xPownm1;
        return xPown;
    }
    public static void main (String args[]){
       Scanner sc =new Scanner (System.in);
       System.out.println("Enter the base(x):");
       int x = sc.nextInt();
       
       System.out.println("Enter the power (n):");
       int n = sc.nextInt();
    
        int ans = calcPower(x, n);
        System.out.println(ans);
    }
}
